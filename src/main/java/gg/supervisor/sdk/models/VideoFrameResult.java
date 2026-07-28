package gg.supervisor.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One analysed frame, with the point in the clip it came from so a caller can
 * seek straight to it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record VideoFrameResult(
        @JsonProperty("timestamp_ms") long timestampMs,
        boolean flagged,
        List<String> labels,
        @JsonProperty("extracted_text") String extractedText) {
}
