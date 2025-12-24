package com.adm.app.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CaseWResponseDto {

	private String branchname;

	private String fullName;

	private String mobileNo;

	private String email;

	private LocalDate birthdate;

	private String gender;

	private LocalDate createdat;

	private LocalDate updatedat;

	private String accountstatus;
}
