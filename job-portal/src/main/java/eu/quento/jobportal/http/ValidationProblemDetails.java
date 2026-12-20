package eu.quento.jobportal.http;

import lombok.Getter;
import org.springframework.http.ProblemDetail;

import java.util.List;
import java.util.Map;

@Getter
public final class ValidationProblemDetails extends ProblemDetail {

    private final Map<String, List<String>> errors;

    private ValidationProblemDetails(ProblemDetail source, Map<String, List<String>> errors) {
        super(source);
        setDetail("One or more validation errors occurred.");
        this.errors = Map.copyOf(errors);
    }

    public static ValidationProblemDetails fromProblemDetail(ProblemDetail source, Map<String, List<String>> errors) {
        return new ValidationProblemDetails(source, errors);
    }

}
