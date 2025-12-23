package com.adm.app.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.adm.app.dto.PlanRequestDto;
import com.adm.app.dto.PlanResponseDto;
import com.adm.app.entity.Plan;
import com.adm.app.enums.AccountStatus;

public interface PlanService {

	ResponseEntity<PlanResponseDto> savePlan(PlanRequestDto requestdto);

	ResponseEntity<PlanResponseDto> getplan(int id);

	ResponseEntity<List<PlanResponseDto>> getAllPlans();

	ResponseEntity<String> updateplan(PlanRequestDto requestdto, int id);

	ResponseEntity<String> deletePlan(int id);

	ResponseEntity<String> editplan(AccountStatus status, int id);

}
