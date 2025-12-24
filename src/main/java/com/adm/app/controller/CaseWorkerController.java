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

import com.adm.app.dto.CaseWRequestDto;
import com.adm.app.dto.CaseWResponseDto;
import com.adm.app.entity.CaseWorker;
import com.adm.app.enums.AccountStatus;
import com.adm.app.service.CaseWorkerService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/admin/caseworkers")
public class CaseWorkerController {

	private final CaseWorkerService cservice;

	@PostMapping(produces = { "application/xml", "application/json" }, consumes = { "application/xml",
			"application/json" })
	public ResponseEntity<CaseWResponseDto> addworker(@Valid @RequestBody CaseWRequestDto requestdto) {
		log.info("POST /users - User creation request received for email: {}", requestdto.getEmail());
		ResponseEntity<CaseWResponseDto> responsedto = cservice.saveWorker(requestdto);
		log.info("POST /users - User created successfully for email: {}", requestdto.getEmail());
		return responsedto;
	}

	@GetMapping(value = "/{id}", produces = { "application/xml", "application/json" })
	public ResponseEntity<CaseWResponseDto> getWorker(@PathVariable int id) {
		log.info("GET /users/{} - Fetch user request received", id);
		return cservice.getworker(id);
	}

	@GetMapping
	public ResponseEntity<List<CaseWResponseDto>> getAllWorker() {
		log.info("GET /users - Fetch all users request received");
		return cservice.getAllWorker();
	}

	@PatchMapping(value = "/{id}")
	public ResponseEntity<String> editWorker(@RequestParam AccountStatus status, @PathVariable int id) {
		log.info("EDIT /users/{} - Edit user request received", id);
		return cservice.editWorker(id, status);
	}

	@PutMapping(value = "/{id}", consumes = { "application/xml", "application/json" })
	public ResponseEntity<String> updateWorker(@Valid @RequestBody CaseWRequestDto requestDto, @PathVariable int id) {
		log.info("UPDATE /users/{} - Update user request received", id);
		return cservice.updateWorker(id, requestDto);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<String> deleteWorker(@PathVariable int id) {
		log.info("DELETE /users/{} - Delete user request received", id);
		return cservice.deleteWorker(id);
	}

}
