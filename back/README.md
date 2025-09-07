# Comment Processing API

This project provides a REST API for processing and analyzing comments using artificial intelligence with LangChain4j and OpenAI integration.

## Key Technologies

- **Java 21** with Records
- **Quarkus 3.26.2** as framework
- **LangChain4j** with **OpenAI integration** for AI-powered sentiment analysis
- **SmallRye OpenAPI** for API documentation and contracts
- **Univocity CSV Parser** for robust CSV file processing
- **Jackson** for JSON serialization
- **RestEasy Reactive** for REST APIs
- **Maven** as build tool

## API Documentation

The API includes comprehensive OpenAPI documentation with detailed schemas and examples. Access it at:
- **Swagger UI**: `http://localhost:8080/q/swagger-ui`
- **OpenAPI Spec**: `http://localhost:8080/q/openapi`

## Available Endpoints

### 1. Analyze Single Comment Sentiment (GET)
**GET** `/comments/sentiment/{comment}`

Analyzes the sentiment of a single comment sent as URL parameter.

**Example:**
```bash
curl http://localhost:8080/comments/sentiment/I%20love%20this%20product
```

**Response:**
```json
{
  "comment": "I love this product",
  "sentiment": "GOOD"
}
```

### 2. ⭐ Analyze Sentiment from CSV File (Featured Endpoint)
**POST** `/comments/sentiment/csv`

Processes a CSV file using **Univocity CSV Parser** for robust analysis and generates comprehensive AI-powered feedback using **OpenAI integration**.

**Content-Type:** `multipart/form-data`

**Parameters:**
- `file`: CSV file to process (required)
- `fileName`: File name (optional)

**CSV Processing Features:**
- ✅ Automatic line separator detection
- ✅ Automatic header handling
- ✅ Support for quotes and special characters
- ✅ Automatically ignores empty lines
- ✅ Automatic whitespace trimming
- ✅ UTF-8 encoding support
- ✅ Robust per-row error handling
- ⭐ **OpenAI-powered sentiment analysis**
- ⭐ **AI-generated feedback and improvement suggestions**

**Expected CSV Format:**
```csv
comment,author,date
"I love this product! It's amazing.",John Doe,2025-01-01
"Not bad but could be better",Jane Smith,2025-01-02
"Terrible experience, very disappointed",Bob Johnson,2025-01-03
```

**Example with curl:**
```bash
curl -X POST http://localhost:8080/comments/sentiment/csv \
  -F "file=@sample-comments.csv" \
  -F "fileName=sample-comments.csv"
```

**Example with HTML form:**
```html
<form action="http://localhost:8080/comments/sentiment/csv" method="post" enctype="multipart/form-data">
  <input type="file" name="file" accept=".csv" required>
  <input type="text" name="fileName" placeholder="File name">
  <button type="submit">Analyze CSV</button>
</form>
```

**Complete Response Structure:**
```json
{
  "sentiments": [
    {
      "comment": "I love this product! It's amazing.",
      "sentiment": "GOOD"
    },
    {
      "comment": "Not bad but could be better",
      "sentiment": "NEUTRAL"
    },
    {
      "comment": "Terrible experience, very disappointed",
      "sentiment": "BAD"
    }
  ],
  "feedback": {
    "negativeSummary": "Users complained about poor experience and disappointment with the service quality.",
    "positiveSummary": "Users praised the product quality and expressed satisfaction with amazing features.",
    "improvementFeedback": "Focus on improving service quality and addressing customer disappointment to convert negative feedback. Maintain the positive aspects that users love while working on consistency."
  },
  "totalComments": 3
}
```

## Response Schema Documentation

The API uses comprehensive OpenAPI schemas that are fully documented:

### SentimentAnalysisResult
- **sentiments**: Array of individual sentiment analysis results
- **feedback**: AI-generated feedback and improvement suggestions
- **totalComments**: Total number of processed comments

### SentimentResponse
- **comment**: Original comment text
- **sentiment**: Analyzed sentiment (GOOD, BAD, or NEUTRAL)

### FeedbackResponse
- **negativeSummary**: Summary of negative comments and common issues
- **positiveSummary**: Summary of positive comments and strengths
- **improvementFeedback**: AI-generated suggestions for improvement

## Sentiment Types

The analysis returns the following sentiment types defined in the `AnalysisType` enum:

- **GOOD**: Positive sentiment
- **BAD**: Negative sentiment
- **NEUTRAL**: Neutral sentiment

## OpenAI Integration

This API leverages **LangChain4j with OpenAI** for:
- Advanced sentiment analysis with contextual understanding
- AI-powered feedback generation
- Intelligent improvement suggestions
- Natural language processing of complex comments

### Configuration
The OpenAI integration is configured through Quarkus properties. Ensure you have:
```properties
# application.properties
quarkus.langchain4j.openai.api-key=your-openai-api-key
quarkus.langchain4j.openai.chat-model.model-name=gpt-3.5-turbo
```

## Project Architecture

```
CommentController (REST Layer)
├── @Tag, @Operation, @APIResponse annotations
├── OpenAPI schema documentation
└── CommentService (Business Logic)
    ├── OpenAI Sentiment Analysis (LangChain4j)
    └── AI Feedback Generation
```

### CSV Analysis Flow with OpenAI:
1. **File Upload**: Receives CSV file via multipart form
2. **CSV Parsing**: Processes CSV with Univocity Parser
3. **AI Analysis**: Analyzes each comment using OpenAI via LangChain4j
4. **Feedback Generation**: Generates comprehensive AI feedback
5. **Response**: Returns complete analysis with AI insights

## Key Improvements

### ✅ OpenAPI Documentation
- Complete API contract with schema definitions
- Detailed endpoint documentation with examples
- Response body schemas fully documented
- Interactive Swagger UI for testing

### ✅ OpenAI Integration
- Advanced AI-powered sentiment analysis
- Contextual understanding of complex comments
- Natural language feedback generation
- Scalable AI processing

### ✅ Robust CSV Processing
- Replaced manual parser with proven Univocity library
- Better handling of edge cases (quotes, special characters)
- Flexible and optimized configuration
- Automatic format detection

### ✅ Modern API Design
- Eliminated deprecated `@MultipartForm`
- Uses `@BeanParam` following Quarkus best practices
- Future-compatible implementation
- RESTful design principles

### ✅ Centralized Architecture
- Business logic centralized in `CommentService`
- Controllers focused on HTTP handling only
- Easy testing and maintenance
- Clean separation of concerns

## Running the Project

```bash
# Compile and run in development mode
./mvnw.cmd quarkus:dev

# The application will be available at http://localhost:8080
# Access API documentation at http://localhost:8080/q/swagger-ui
```

## Sample Files

- **sample-comments.csv**: Example CSV file in the root directory
- **test-comments.csv**: Additional test data
- **demo.csv**: Demo file for testing

## API Testing

You can test the API using:
1. **Swagger UI**: Interactive testing at `http://localhost:8080/q/swagger-ui`
2. **curl**: Command line examples provided above
3. **Postman**: Import the OpenAPI spec from `http://localhost:8080/q/openapi`
4. **HTML forms**: For file upload testing

## Error Handling

The API provides comprehensive error handling:
- **400 Bad Request**: Invalid file format, missing required fields
- **500 Internal Server Error**: Processing errors with detailed messages
- **Validation**: File type validation (CSV only)
- **Empty file handling**: Graceful handling of empty or invalid CSV files

## Development Features

- **Hot reload**: Automatic recompilation in dev mode
- **Live API docs**: Updated documentation on code changes
- **Comprehensive logging**: Detailed processing information
- **Flexible configuration**: Environment-based configuration support
