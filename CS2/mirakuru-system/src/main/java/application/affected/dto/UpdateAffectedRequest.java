package com.team.arrow.application.affected.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateAffectedRequest {
    private String riskLevel;
    private String location;
    private String status;
    private String notes;
}
