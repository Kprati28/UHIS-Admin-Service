package com.adm.app.dto;

import java.time.LocalDate;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.adm.app.enums.AccountStatus;

import lombok.Data;

@Data
public class PlanResponseDto {

	private String planName;

	private String description;

	private String category;

	private String accountstatus;

	private String eligibility;

	private LocalDate startDate;

	private LocalDate enddate;
}
