package eu.quento.jobportal.model.response;

import java.math.BigDecimal;
import java.time.Instant;

public record CompanyResponseDto(long id, String name, String logo, String industry, String size, BigDecimal rating,
                                 String locations, Integer founded, String description, Integer noOfEmployees,
                                 String website, Instant createdAt) {
}
