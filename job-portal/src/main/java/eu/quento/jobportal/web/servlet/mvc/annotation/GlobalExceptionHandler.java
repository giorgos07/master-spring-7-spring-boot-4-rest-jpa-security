package eu.quento.jobportal.web.servlet.mvc.annotation;

import eu.quento.jobportal.http.ValidationProblemDetails;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@NullMarked
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final String RFC9110 = "https://tools.ietf.org/html/rfc9110#section-";
    private static final String RFC6585 = "https://tools.ietf.org/html/rfc6585#section-";
    private static final URI BLANK = URI.create("about:blank");

    private static final Map<Integer, URI> TYPES = Map.ofEntries(
            Map.entry(400, URI.create(RFC9110 + "15.5.1")),
            Map.entry(401, URI.create(RFC9110 + "15.5.2")),
            Map.entry(403, URI.create(RFC9110 + "15.5.4")),
            Map.entry(404, URI.create(RFC9110 + "15.5.5")),
            Map.entry(405, URI.create(RFC9110 + "15.5.6")),
            Map.entry(406, URI.create(RFC9110 + "15.5.7")),
            Map.entry(409, URI.create(RFC9110 + "15.5.10")),
            Map.entry(413, URI.create(RFC9110 + "15.5.14")),
            Map.entry(415, URI.create(RFC9110 + "15.5.16")),
            Map.entry(422, URI.create(RFC9110 + "15.5.21")),
            Map.entry(429, URI.create(RFC6585 + "4")),
            Map.entry(500, URI.create(RFC9110 + "15.6.1")),
            Map.entry(503, URI.create(RFC9110 + "15.6.4"))
    );

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleNotHandledException(Exception exception) {
        log.error("Unhandled exception", exception);
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred.");
    }

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        Map<String, List<@Nullable String>> errors = ex
                .getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.groupingBy(
                        FieldError::getField,
                        LinkedHashMap::new,
                        Collectors.mapping(FieldError::getDefaultMessage, Collectors.toList()))
                );

        var validationProblem = ValidationProblemDetails.fromProblemDetail(ex.getBody(), errors);
        return handleExceptionInternal(ex, validationProblem, headers, status, request);
    }

    @Override
    protected ResponseEntity<Object> createResponseEntity(
            @Nullable Object body,
            HttpHeaders headers,
            HttpStatusCode statusCode,
            WebRequest request) {

        if (body instanceof ProblemDetail problem && (problem.getType() == null || BLANK.equals(problem.getType()))) {
            problem.setType(TYPES.getOrDefault(statusCode.value(), BLANK));
        }

        return super.createResponseEntity(body, headers, statusCode, request);
    }

}
