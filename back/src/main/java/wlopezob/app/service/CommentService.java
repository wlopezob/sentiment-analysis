package wlopezob.app.service;

import wlopezob.app.dto.CommentDto;
import wlopezob.app.dto.SentimentAnalysisResult;
import wlopezob.app.dto.SentimentResponse;
import java.io.InputStream;
import java.util.List;

public interface CommentService {
    
   
    /**
     * Analyzes the sentiment of a single comment using AI
     * @param comment the comment text to analyze
     * @return sentiment response containing the comment and its classification
     */
    SentimentResponse analyzeSentiment(String comment);
    
    /**
     * Processes a CSV file where the first column contains comments
     * and analyzes the sentiment of each comment
     * @param csvInputStream the CSV file input stream
     * @return list of sentiment responses for each comment in the file
     */
    List<SentimentResponse> analyzeSentimentFromCsv(InputStream csvInputStream);
    
    /**
     * Processes a CSV file, analyzes sentiments and generates feedback
     * @param csvInputStream the CSV file input stream
     * @return analysis result containing sentiments and feedback
     */
    SentimentAnalysisResult analyzeSentimentFromCsvWithFeedback(InputStream csvInputStream);
}
