package eu.quento.jobportal.controller;

import eu.quento.jobportal.constants.ApiConstants;
import eu.quento.jobportal.model.response.CompanyResponseDto;
import eu.quento.jobportal.model.response.JobsResponseDto;
import eu.quento.jobportal.service.abstraction.ICompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.javatuples.Pair;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/companies", version = "1.0")
@RequiredArgsConstructor
@SuppressWarnings("SpringApiVersioningConfigurationInspection")
@Tag(name = "Companies", description = "Companies API")
@ApiResponse(
        responseCode = "500",
        description = "Internal Server Error",
        content = {@Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(implementation = ProblemDetail.class))}
)
public class CompanyController {

    private final ICompanyService companyService;

    @GetMapping
    @Operation(
            summary = "Get Companies List",
            description = "Retrieves a list of all available companies in the store.",
            tags = {"Companies"}
    )
    @ApiResponse(
            responseCode = "200",
            description = "OK",
            content = {
                    @Content(mediaType = ApiConstants.VERSION_CONTENT_TYPE_HEADER, array = @ArraySchema(schema = @Schema(implementation = CompanyResponseDto.class))),
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema = @Schema(implementation = CompanyResponseDto.class))),
            }
    )
    public ResponseEntity<List<CompanyResponseDto>> getCompaniesList() {
        List<CompanyResponseDto> companies = companyService.getCompaniesList();
        return ResponseEntity.ok().body(companies);
    }

    @GetMapping("{companyId}/jobs")
    @Operation(
            summary = "Get Companies Active Jobs List",
            description = "Retrieves a list of all the active jobs posted by the specified company.",
            tags = {"Companies"}
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = {
                            @Content(mediaType = ApiConstants.VERSION_CONTENT_TYPE_HEADER, array = @ArraySchema(schema = @Schema(implementation = JobsResponseDto.class))),
                            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema = @Schema(implementation = JobsResponseDto.class)))
                    }
            ),
            @ApiResponse(responseCode = "204", description = "No Content"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Not Found",
                    content = {@Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(implementation = ProblemDetail.class))}
            )
    })
    public ResponseEntity<List<JobsResponseDto>> getCompanyJobsList(
            @PathVariable long companyId,
            HttpServletRequest request) {

        Optional<Pair<CompanyResponseDto, List<JobsResponseDto>>> result = companyService.getCompanyJobsList(companyId);

        if (result.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No resource found at path " + request.getRequestURI());
        }

        List<JobsResponseDto> jobs = result.get().getValue1();

        if (jobs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok().body(jobs);
    }

}
