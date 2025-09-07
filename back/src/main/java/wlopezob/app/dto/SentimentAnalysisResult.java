package wlopezob.app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import java.util.List;

@Schema(
    name = "SentimentAnalysisResult",
    description = "Result of sentiment analysis for multiple comments from CSV file"
)
public record SentimentAnalysisResult(
    @JsonProperty("sentiments") 
    @Schema(description = "List of sentiment analysis results for each comment")
    List<SentimentResponse> sentiments,
    
    @JsonProperty("feedback") 
    @Schema(description = "AI-generated feedback and summary of the sentiment analysis")
    FeedbackResponse feedback,
    
    @JsonProperty("totalComments") 
    @Schema(description = "Total number of comments processed", example = "10")
    int totalComments
) {}
