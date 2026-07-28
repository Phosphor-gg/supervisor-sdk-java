package gg.supervisor.sdk.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** Request to moderate a short video. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record VideoModerationRequest(
        /** Base64-encoded video, optionally with a {@code data:video/...;base64,} prefix. */
        String video,
        ModerationModel model,
        @JsonProperty("enabled_labels") List<ModerationLabel> enabledLabels,
        @JsonProperty("include_implicit") Boolean includeImplicit) {

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String video;
        private ModerationModel model;
        private List<ModerationLabel> enabledLabels;
        private Boolean includeImplicit;

        public Builder video(String video) { this.video = video; return this; }
        public Builder model(ModerationModel model) { this.model = model; return this; }
        public Builder enabledLabels(List<ModerationLabel> labels) { this.enabledLabels = labels; return this; }
        public Builder includeImplicit(boolean includeImplicit) { this.includeImplicit = includeImplicit; return this; }

        public VideoModerationRequest build() {
            return new VideoModerationRequest(video, model, enabledLabels, includeImplicit);
        }
    }
}
