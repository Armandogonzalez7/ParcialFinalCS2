package com.team.arrow.application.affected.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffectedResponse {
    private String id;
    private String firstName;
    private String lastName;
    private String riskLevel;
    private String status;
    private Set<String> capabilities;
    private String location;
    private LocalDateTime registrationDate;
    private LocalDateTime lastUpdateDate;
    private String notes;
    private boolean isHighThreat;
    private boolean isActive;
}
