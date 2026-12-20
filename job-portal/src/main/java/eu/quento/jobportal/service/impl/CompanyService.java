package eu.quento.jobportal.service.impl;

import eu.quento.jobportal.data.entity.Company;
import eu.quento.jobportal.data.entity.Job;
import eu.quento.jobportal.model.response.CompanyResponseDto;
import eu.quento.jobportal.model.response.JobsResponseDto;
import eu.quento.jobportal.repository.CompanyRepository;
import eu.quento.jobportal.repository.JobRepository;
import eu.quento.jobportal.service.abstraction.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.javatuples.Pair;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyService implements ICompanyService {

    private static final String ACTIVE_STATUS = "Active";

    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;

    @Override
    public List<CompanyResponseDto> getCompaniesList() {
        List<Company> companies = companyRepository.findAll();

        return companies
                .stream()
                .map(this::toCompanyResponseDto)
                .toList();
    }

    @Override
    public Optional<Pair<CompanyResponseDto, List<JobsResponseDto>>> getCompanyJobsList(Long companyId) {
        Optional<Company> company = companyRepository.findById(companyId);

        if (company.isEmpty()) {
            return Optional.empty();
        }

        CompanyResponseDto companyResponseDto = toCompanyResponseDto(company.get());

        List<JobsResponseDto> jobsResponseDtoList = jobRepository
                .findByCompanyIdAndStatus(companyId, ACTIVE_STATUS)
                .stream()
                .map(this::toJobsResponseDto)
                .toList();

        return Optional.of(new Pair<>(companyResponseDto, jobsResponseDtoList));
    }

    private CompanyResponseDto toCompanyResponseDto(@NonNull Company company) {
        return new CompanyResponseDto(company.getId(), company.getName(), company.getLogo(), company.getIndustry(), company.getSize(),
                company.getRating(), company.getLocations(), company.getFounded(), company.getDescription(), company.getNoOfEmployees(),
                company.getWebsite());
    }

    private JobsResponseDto toJobsResponseDto(@NonNull Job job) {
        return new JobsResponseDto(job.getId(), job.getTitle(), job.getLocation(), job.getWorkType(), job.getJobType(), job.getCategory(),
                job.getExperienceLevel(), job.getSalaryMin(), job.getSalaryMax(), job.getSalaryCurrency(), job.getSalaryPeriod(), job.getDescription(),
                job.getRequirements(), job.getBenefits(), job.getPostedDate(), job.getApplicationDeadline(), job.getApplicationsCount(),
                job.getFeatured(), job.getUrgent(), job.getRemote(), job.getStatus());
    }
}
