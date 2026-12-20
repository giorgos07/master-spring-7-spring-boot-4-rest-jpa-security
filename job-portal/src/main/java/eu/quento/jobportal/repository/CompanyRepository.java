package eu.quento.jobportal.repository;

import eu.quento.jobportal.data.entity.Company;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    @EntityGraph(attributePaths = "jobs")
    Optional<Company> findWithJobsById(Long id);

}
