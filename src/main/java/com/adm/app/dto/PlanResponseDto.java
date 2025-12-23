package com.adm.app.dto;

import java.time.LocalDate;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.adm.app.enums.AccountStatus;

import lombok.Data;

@Data
public class PlanResponseDto {
	@NotBlank(message = "Plan name is required")
	private String planName;

	@NotBlank(message = "Decription of plan is required")
	private String description;
	

	@NotBlank(message = "Choose Category for plan")
	private String category;

	@NotNull(message = "Accountstatus is must")
	private AccountStatus accountstatus;

	@NotBlank(message = "Eligibility must be checked before apply")
	private String eligibility;

	private LocalDate startDate;

	private LocalDate enddate;
}
