package gg.supervisor.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import gg.supervisor.sdk.models.VideoModerationResponse;
import org.junit.jupiter.api.Test;

class VideoModerationTest {

    private static final String RESPONSE = """
            {
              "flagged": true,
              "labels": ["violence"],
              "frames": [
                {"timestamp_ms": 0, "flagged": false, "labels": []},
                {"timestamp_ms": 2133, "flagged": true, "labels": ["violence"]}
              ],
              "frames_analysed": 2,
              "duration_secs": 6.4,
              "codec": "h264",
              "decoder": "nvdec",
              "some_future_field": 1
            }
            """;

    @Test
    void oversizedVideoNeverLeavesTheMachine() {
        SupervisorClient client = SupervisorClient.builder()
                .apiKey("sk_test")
                .baseUrl("http://unused.invalid")
                .build();
        byte[] tooBig = new byte[SupervisorClient.MAX_VIDEO_BYTES + 1];

        // No transport involved: if the client tried to upload, this would fail
        // with a connection error instead. It must fail on the local check.
        IllegalArgumentException error =
                assertThrows(IllegalArgumentException.class, () -> client.moderateVideo(tooBig));
        assertTrue(error.getMessage().contains("limit is"), error.getMessage());
    }

    @Test
    void parsesTheVideoResponseIncludingFrameTimestamps() throws Exception {
        VideoModerationResponse result =
                new ObjectMapper().readValue(RESPONSE, VideoModerationResponse.class);

        assertTrue(result.isFlagged());
        assertEquals(2, result.framesAnalysed());
        assertEquals(6.4, result.durationSecs());
        assertEquals("nvdec", result.decoder());
        // Timestamps are the point: they locate the flagged moment in the clip.
        assertEquals(0, result.frames().get(0).timestampMs());
        assertEquals(2133, result.frames().get(1).timestampMs());
        assertTrue(result.frames().get(1).flagged());
    }
}
