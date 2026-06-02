package infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "affected")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffectedJpaEntity {
    @Id
    private String id;

    private String firstName;
    private String lastName;

    private String riskLevel;
    private String status;

    @ElementCollection
    @CollectionTable(name = "affected_capabilities", joinColumns = @JoinColumn(name = "affected_id"))
    @Column(name = "capability")
    private java.util.Set<String> capabilities;

    private String location;
    private LocalDateTime registrationDate;
    private LocalDateTime lastUpdateDate;

    @Lob
    private String notes;
}
