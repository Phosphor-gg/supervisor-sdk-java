package gg.supervisor.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Result of moderating a video. Label fields are plain strings (not the
 * ModerationLabel enum) so new or aliased labels returned by the server pass
 * through instead of failing deserialization.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record VideoModerationResponse(
        /** True when any analysed frame was flagged. */
        boolean flagged,
        /** Union of the labels across every analysed frame. */
        List<String> labels,
        List<VideoFrameResult> frames,
        @JsonProperty("frames_analysed") int framesAnalysed,
        @JsonProperty("duration_secs") double durationSecs,
        /** Container codec as detected, e.g. "h264". */
        String codec,
        /**
         * Which decoder ran, "nvdec" or "cpu". Reported so a silent fall back to
         * software decode is visible rather than internal.
         */
        String decoder) {

    /** Returns true if any frame was flagged. */
    public boolean isFlagged() {
        return flagged;
    }
}
