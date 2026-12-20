package eu.quento.jobportal.service.abstraction;

import eu.quento.jobportal.model.response.CompanyResponseDto;
import eu.quento.jobportal.model.response.JobsResponseDto;
import org.javatuples.Pair;

import java.util.List;
import java.util.Optional;

public interface ICompanyService {
    List<CompanyResponseDto> getCompaniesList();
    Optional<Pair<CompanyResponseDto, List<JobsResponseDto>>> getCompanyJobsList(Long companyId);
}
