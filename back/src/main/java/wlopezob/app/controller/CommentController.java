package wlopezob.app.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import wlopezob.app.dto.FileUploadForm;
import wlopezob.app.dto.SentimentAnalysisResult;
import wlopezob.app.dto.SentimentResponse;
import wlopezob.app.service.CommentService;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;


@Path("/comments")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Comments", description = "Operations related to comment sentiment analysis")
public class CommentController {

    @Inject
    CommentService commentService;


    @GET
    @Path("/sentiment/{comment}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response analyzeSentimentGet(@PathParam("comment") String comment) {
        try {
            if (comment == null || comment.trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Comment cannot be null or empty\"}")
                    .build();
            }

            SentimentResponse response = commentService.analyzeSentiment(comment);
            
            return Response.ok(response).build();
            
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("{\"error\": \"" + e.getMessage() + "\"}")
                .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"An error occurred while analyzing sentiment: " + e.getMessage() + "\"}")
                .build();
        }
    }

    @POST
    @Path("/sentiment/csv")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
        summary = "Analyze sentiment from CSV file", 
        description = "Upload a CSV file with comments and analyze their sentiment using OpenAI"
    )
    @APIResponses({
        @APIResponse(
            responseCode = "200", 
            description = "Sentiment analysis completed successfully",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON,
                schema = @Schema(implementation = SentimentAnalysisResult.class)
            )
        ),
        @APIResponse(
            responseCode = "400", 
            description = "Bad request - Invalid file or missing required fields",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
        ),
        @APIResponse(
            responseCode = "500", 
            description = "Internal server error",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
        )
    })
    public Response analyzeSentimentFromCsv(
        @RequestBody(
            description = "CSV file containing comments to analyze",
            required = true,
            content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA)
        )
        @BeanParam FileUploadForm form) {
        try {
            if (form == null || form.file == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"CSV file is required\"}")
                    .build();
            }

            // Validate file extension if fileName is provided
            if (form.fileName != null && !form.fileName.toLowerCase().endsWith(".csv")) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Only CSV files are supported\"}")
                    .build();
            }

            SentimentAnalysisResult result = commentService.analyzeSentimentFromCsvWithFeedback(form.file);
            
            if (result.sentiments().isEmpty()) {
                return Response.ok()
                    .entity("{\"message\": \"No valid comments found in the CSV file\", \"sentiments\": [], \"feedback\": \"No comments to analyze\", \"totalComments\": 0}")
                    .build();
            }

            return Response.ok(result).build();
            
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                .entity("{\"error\": \"" + e.getMessage() + "\"}")
                .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"An error occurred while processing CSV file: " + e.getMessage() + "\"}")
                .build();
        }
    }
}
