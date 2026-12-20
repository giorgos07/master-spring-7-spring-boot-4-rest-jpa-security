package eu.quento.jobportal.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "companies")
@Getter
@Setter
public class Company extends AuditableEntity {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "logo", length = 500)
    private String logo;

    @Column(name = "industry", nullable = false, length = 100)
    private String industry;

    @Column(name = "size", nullable = false, length = 50)
    private String size;

    @Column(name = "rating", nullable = false, precision = 3, scale = 2)
    private BigDecimal rating;

    @Column(name = "locations", length = 1000)
    private String locations;

    @Column(name = "founded", nullable = false)
    private Integer founded;

    @Column(name = "description")
    @Lob
    private String description;

    @Column(name = "no_of_employees")
    private Integer noOfEmployees;

    @Column(name = "website", length = 500)
    private String website;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Job> jobs = new ArrayList<>();

}
