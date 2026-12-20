package eu.quento.jobportal.service.impl;

import eu.quento.jobportal.data.entity.Company;
import eu.quento.jobportal.data.entity.Job;
import eu.quento.jobportal.model.response.CompanyResponseDto;
import eu.quento.jobportal.model.response.JobsResponseDto;
import eu.quento.jobportal.repository.CompanyRepository;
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

    private final CompanyRepository companyRepository;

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
        Optional<Company> company = companyRepository.findWithJobsById(companyId);

        if (company.isEmpty()) {
            return Optional.empty();
        }

        CompanyResponseDto companyResponseDto = toCompanyResponseDto(company.get());

        List<JobsResponseDto> jobsResponseDtoList = company
                .get()
                .getJobs()
                .stream()
                .map(this::toJobsResponseDto)
                .toList();

        return Optional.of(new Pair<>(companyResponseDto, jobsResponseDtoList));
    }

    private CompanyResponseDto toCompanyResponseDto(@NonNull Company company) {
        return new CompanyResponseDto(company.getId(), company.getName(), company.getLogo(), company.getIndustry(), company.getSize(),
                company.getRating(), company.getLocations(), company.getFounded(), company.getDescription(), company.getNoOfEmployees(),
                company.getWebsite(), company.getCreatedAt());
    }

    private JobsResponseDto toJobsResponseDto(@NonNull Job job) {
        return new JobsResponseDto();
    }
}
