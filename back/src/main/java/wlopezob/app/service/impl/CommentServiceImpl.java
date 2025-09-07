package wlopezob.app.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.univocity.parsers.csv.CsvParser;
import com.univocity.parsers.csv.CsvParserSettings;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import wlopezob.app.dto.AnalysisType;
import wlopezob.app.dto.CommentDto;
import wlopezob.app.dto.FeedbackResponse;
import wlopezob.app.dto.SentimentAnalysisResult;
import wlopezob.app.dto.SentimentResponse;
import wlopezob.app.service.CommentService;
import wlopezob.app.service.ia.SentimentClassifier;
import wlopezob.app.service.ia.SentimentFeedback;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class CommentServiceImpl implements CommentService {

    @Inject
    SentimentClassifier sentimentClassifier;

    @Inject
    SentimentFeedback sentimentFeedback;
  
    @Override
    public SentimentResponse analyzeSentiment(String comment) {
        if (comment == null || comment.trim().isEmpty()) {
            throw new IllegalArgumentException("Comment cannot be null or empty");
        }
        
        try {
            String sentiment = sentimentClassifier.classifySentiment(comment.trim());
            return new SentimentResponse(comment, sentiment);
        } catch (Exception e) {
            throw new RuntimeException("Failed to analyze sentiment: " + e.getMessage(), e);
        }
    }
    
    @Override
    public List<SentimentResponse> analyzeSentimentFromCsv(InputStream csvInputStream) {
        if (csvInputStream == null) {
            throw new IllegalArgumentException("CSV input stream cannot be null");
        }
        
        List<SentimentResponse> results = new ArrayList<>();
        
        try {
            // Configure CSV parser settings
            CsvParserSettings settings = new CsvParserSettings();
            settings.setHeaderExtractionEnabled(true); // First line contains headers
            settings.setSkipEmptyLines(true);
            settings.setIgnoreLeadingWhitespaces(true);
            settings.setIgnoreTrailingWhitespaces(true);
            settings.setLineSeparatorDetectionEnabled(true);
            
            // Create the parser
            CsvParser parser = new CsvParser(settings);
            
            // Parse all records from the input stream
            List<String[]> allRows = parser.parseAll(new InputStreamReader(csvInputStream, StandardCharsets.UTF_8));
            
            // Process each row
            for (int i = 0; i < allRows.size(); i++) {
                String[] row = allRows.get(i);
                int lineNumber = i + 2; // +2 because header is line 1, and array is 0-indexed
                
                // Check if the row has at least one column and the first column (comment) is not empty
                if (row.length > 0 && row[0] != null && !row[0].trim().isEmpty()) {
                    String comment = row[0].trim();
                    
                    try {
                        String sentiment = sentimentClassifier.classifySentiment(comment);
                        results.add(new SentimentResponse(comment, sentiment));
                    } catch (Exception e) {
                        // Log error but continue processing other comments
                        System.err.println("Error analyzing sentiment for line " + lineNumber + ": " + e.getMessage());
                        // Add a result with error indicator
                        results.add(new SentimentResponse(comment, "ERROR"));
                    }
                } else {
                    System.err.println("Skipping empty comment on line " + lineNumber);
                }
            }
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to process CSV file: " + e.getMessage(), e);
        }
        
        return results;
    }
    
    @Override
    public SentimentAnalysisResult analyzeSentimentFromCsvWithFeedback(InputStream csvInputStream) {
        if (csvInputStream == null) {
            throw new IllegalArgumentException("CSV input stream cannot be null");
        }

        try {
            // First, analyze all sentiments from CSV
            List<SentimentResponse> sentimentResponses = analyzeSentimentFromCsv(csvInputStream);
            
            // Convert List<SentimentResponse> to JSON string for external service
            ObjectMapper objectMapper = new ObjectMapper();
            String sentimentResponsesJson = objectMapper.writeValueAsString(sentimentResponses);
            
            // Generate feedback based on the sentiment analysis results
            FeedbackResponse feedback = sentimentFeedback.feedback(sentimentResponsesJson);
            
            // Return the complete analysis result
            return new SentimentAnalysisResult(
                sentimentResponses,
                feedback,
                sentimentResponses.size()
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to process CSV file with feedback: " + e.getMessage(), e);
        }
    }
}
