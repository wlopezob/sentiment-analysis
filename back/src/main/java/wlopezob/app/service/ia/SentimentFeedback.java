package wlopezob.app.service.ia;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;
import wlopezob.app.dto.FeedbackResponse;

@RegisterAiService
@ApplicationScoped
@SystemMessage("""
    You are an agent specializing in the analysis of charity events, 
    who analyzes comments with their respective ratings to generate feedback.
    Provide constructive feedback to help improve future events.
    Respond only with the feedback text without any additional formatting.
    Answer in English.
    """)
public interface SentimentFeedback {
@UserMessage("""
        The feedback will consist of three sections.
        1. A summary of all negative comments.
        2. A summary of all positive comments.
        3. Your feedback on everything that can be improved for future events.
        4. Your answer must be in JSON format with the following structure:
        {
          "negativeSummary": "Summary of negative comments",
          "positiveSummary": "Summary of positive comments",
          "improvementFeedback": "Your feedback on improvements"
        }

        ---
        From the following context in JSON format. {context}
        ---
        """)
    FeedbackResponse feedback(String context);
}
