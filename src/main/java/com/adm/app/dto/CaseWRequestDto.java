package com.adm.app.dto;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.adm.app.enums.AccountStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CaseWRequestDto {

	@NotBlank(message = "Branch name is required")
	private String branchname;

	@NotBlank(message = "Full name is required")
	private String fullName;

	@NotNull
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Mobile number must be 10 digits and start with 6, 7, 8, or 9")
	private long mobileNo;

	@Email(message = "Invalid email format")
	@Column(unique = true)
	private String email;

	@Size(min = 6, message = "Password must be at least 6 characters")
	private String password;

	@Past(message = "Birthdate must be in past")
	private LocalDate birthdate;
	
	@NotBlank
	private String gender;

	private LocalDate createdat;

	private LocalDate updatedat;

	private AccountStatus accountstatus;
}
