package com.adm.app.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.adm.app.dto.CaseWRequestDto;
import com.adm.app.dto.CaseWResponseDto;
import com.adm.app.entity.CaseWorker;
import com.adm.app.enums.AccountStatus;

public interface CaseWorkerService {

	ResponseEntity<CaseWResponseDto> saveWorker(CaseWRequestDto requestdto);

	ResponseEntity<CaseWResponseDto> getworker(int id);

	ResponseEntity<List<CaseWResponseDto>> getAllWorker();

	ResponseEntity<String> editWorker(int id, AccountStatus status);

	ResponseEntity<String> updateWorker(int id, CaseWRequestDto requestDto);

	ResponseEntity<String> deleteWorker(int id);

}
