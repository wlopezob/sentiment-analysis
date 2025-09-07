package wlopezob.app.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(
    name = "AnalysisType",
    description = "Sentiment analysis result types",
    enumeration = {"GOOD", "BAD", "NEUTRAL"}
)
public enum AnalysisType {
    @Schema(description = "Positive sentiment")
    GOOD,
    @Schema(description = "Negative sentiment")
    BAD,
    @Schema(description = "Neutral sentiment")
    NEUTRAL
}
