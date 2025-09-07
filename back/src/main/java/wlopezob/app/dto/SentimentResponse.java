package wlopezob.app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(
    name = "SentimentResponse",
    description = "Sentiment analysis result for a single comment"
)
public record SentimentResponse(
    @JsonProperty("comment") 
    @Schema(description = "The original comment text", example = "This product is amazing!")
    String comment,
    
    @JsonProperty("sentiment") 
    @Schema(description = "The analyzed sentiment", example = "GOOD", enumeration = {"GOOD", "BAD", "NEUTRAL"})
    String sentiment
) {}
