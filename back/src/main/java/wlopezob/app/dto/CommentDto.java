package wlopezob.app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CommentDto(
    @JsonProperty("id") Long id,
    @JsonProperty("eventId") String eventId,
    @JsonProperty("commenterName") String commenterName,
    @JsonProperty("description") String description,
    @JsonProperty("analysis") AnalysisType analysis
) {}
