package wlopezob.app.service.ia;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAiService
@ApplicationScoped
@SystemMessage("""
    You are a sentiment analysis classifier. 
    Classify the sentiment of the given comment into one of the following categories: GOOD, BAD, NEUTRAL.
    Respond only with the category name in uppercase letters.
    """)
public interface SentimentClassifier {

    @UserMessage("""
        Here are a few examples:
        - "I love this product." - GOOD
        - "Not bad, but could be better." - NEUTRAL
        - "I'm thoroughly disappointed." - BAD

        Review:
        {review}
        """)
    String classifySentiment(String review);
}
