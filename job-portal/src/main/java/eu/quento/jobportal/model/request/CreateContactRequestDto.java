package eu.quento.jobportal.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

public record CreateContactRequestDto(
        @NotBlank(message = "Email field cannot be empty")
        @Email(message = "Email address provided is invalid")
        String email,

        @NotBlank(message = "Message field cannot be empty")
        @Size(min = 5, max = 500, message = "Message must be between 5 and 500 characters long")
        String message,

        @NotBlank(message = "Name field cannot be empty")
        @Size(min = 5, max = 30, message = "Name must be between 5 and 30 characters long")
        String name,

        @NotBlank(message = "Subject field cannot be empty")
        @Size(min = 5, max = 150, message = "Subject must be between 5 and 150 characters long")
        String subject,

        @NotBlank(message = "User type field cannot be empty")
        @Pattern(regexp = "Job Seeker|Employer|Other")
        String userType) implements Serializable {
}
