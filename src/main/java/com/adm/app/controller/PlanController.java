package com.adm.app.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adm.app.dto.PlanRequestDto;
import com.adm.app.dto.PlanResponseDto;
import com.adm.app.enums.AccountStatus;
import com.adm.app.service.PlanService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/admin/plans")
public class PlanController {

	private final PlanService pservice;

	@PostMapping(produces = { "application/xml", "application/json" }, consumes = { "application/xml",
			"application/json" })
	public ResponseEntity<PlanResponseDto> addPlan(@Valid @RequestBody PlanRequestDto requestdto) {
		log.info("POST /Plan - Plan creation request received");
		return pservice.savePlan(requestdto);
	}

	@GetMapping(value = "/{id}", produces = { "application/xml", "application/json" })
	public ResponseEntity<PlanResponseDto> getplan(@PathVariable int id) {
		log.info("GET /Plan - Fetch Plan request received");
		return pservice.getplan(id);
	}

	@GetMapping
	public ResponseEntity<List<PlanResponseDto>> getAllPlans() {
		log.info("GET /Plan - Fetch All Plans request received");
		return pservice.getAllPlans();
	}

	@PutMapping(value = "/{id}", consumes = { "application/xml", "application/json" })
	public ResponseEntity<String> updatePlan(@RequestBody PlanRequestDto requestdto, @PathVariable int id) {
		log.info("UPDATE /Plan - Update Plan request received");
		return pservice.updateplan(requestdto, id);
	}

	@PatchMapping(value = "/{id}")
	public ResponseEntity<String> editPlan(@RequestParam AccountStatus status, @PathVariable int id) {
		log.info("EDIT /Plan - Edit Plan request received");
		return pservice.editplan(status, id);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<String> deletePlan(@PathVariable int id) {
		log.info("DELET /Plan - Delete Plan request received");
		return pservice.deletePlan(id);
	}
}
