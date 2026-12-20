package eu.quento.jobportal.model.response;

import java.math.BigDecimal;
import java.time.Instant;

public record JobsResponseDto(Long id, String title, String location, String workType, String jobType, String category,
                              String experienceLevel, BigDecimal salaryMin, BigDecimal salaryMax, String salaryCurrency,
                              String salaryPeriod, String description, String requirements, String benefits, Instant postedDate,
                              Instant applicationDeadline, Integer applicationsCount, Boolean featured, Boolean urgent,
                              Boolean remote, String status) {
}
