package eu.quento.jobportal.controller;

import eu.quento.jobportal.constants.ApiConstants;
import eu.quento.jobportal.http.ValidationProblemDetails;
import eu.quento.jobportal.model.request.CreateContactRequestDto;
import eu.quento.jobportal.service.abstraction.IContactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping(value = "/contacts", version = "1.0")
@RequiredArgsConstructor
@SuppressWarnings("SpringApiVersioningConfigurationInspection")
@Tag(name = "Contacts", description = "Contacts API")
@ApiResponse(
        responseCode = "500",
        description = "Internal Server Error",
        content = {@Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(implementation = ProblemDetail.class))}
)
public class ContactController {

    private final IContactService contactService;

    @PostMapping
    @Operation(
            summary = "Create contact",
            description = "Creates a new request for contact into the backend.",
            tags = {"Contacts"}
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Created",
                    content = {@Content(mediaType = ApiConstants.VERSION_CONTENT_TYPE_HEADER, schema = @Schema())}
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Bad Request",
                    content = {@Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(implementation = ValidationProblemDetails.class))}
            )
    })
    public ResponseEntity<Void> createContact(@RequestBody @Valid CreateContactRequestDto request) {
        Long id = contactService.createContact(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
