package wlopezob.app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SentimentRequest(
    @JsonProperty("comment") String comment
) {}
