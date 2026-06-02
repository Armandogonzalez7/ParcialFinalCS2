package com.team.arrow.application.affected.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAffectedRequest {
    private String id;
    private String firstName;
    private String lastName;
    private String riskLevel;
    private Set<String> capabilities;
    private String location;
    private String notes;
}
