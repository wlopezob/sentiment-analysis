package wlopezob.app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 * Response object for sentiment feedback analysis
 */
@Schema(
    name = "FeedbackResponse",
    description = "AI-generated feedback and summary based on sentiment analysis"
)
public record FeedbackResponse(
    @JsonProperty("negativeSummary")
    @Schema(description = "Summary of negative comments and common issues", example = "Users complained about slow customer service and product quality")
    String negativeSummary,
    
    @JsonProperty("positiveSummary") 
    @Schema(description = "Summary of positive comments and strengths", example = "Users praised the user-friendly interface and fast delivery")
    String positiveSummary,
    
    @JsonProperty("improvementFeedback")
    @Schema(description = "AI-generated suggestions for improvement based on the feedback", example = "Consider improving customer service response times and product quality control")
    String improvementFeedback
) {
}
