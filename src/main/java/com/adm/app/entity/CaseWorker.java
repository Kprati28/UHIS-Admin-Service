package com.adm.app.entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.annotations.DynamicUpdate;

import com.adm.app.enums.AccountStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DynamicUpdate
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "caseworker_acc_dtls")
public class CaseWorker {

	@Id
	@SequenceGenerator(sequenceName = "cw_seq", initialValue = 5000, allocationSize = 1, name = "caseworker_seq")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "caseworker_seq")
	private int accountId;

	private String fullName;

	private String mobileNo;

	private String email;

	private String password;

	private String branchname;

	private String gender;

	private LocalDate birthdate;

	private LocalDate createdat;

	private LocalDate updatedat;

	private String accountstatus;

}
