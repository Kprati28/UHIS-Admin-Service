package com.adm.app.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.adm.app.dto.CaseWRequestDto;
import com.adm.app.dto.CaseWResponseDto;
import com.adm.app.entity.CaseWorker;
import com.adm.app.enums.AccountStatus;
import com.adm.app.exception.ProblemOccuredException;
import com.adm.app.exception.UserAlreadyExistsException;
import com.adm.app.exception.UserNotFoundException;
import com.adm.app.repository.CaseWorkerRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CaseWorkerServiceImpl implements CaseWorkerService {

	private final CaseWorkerRepository crepository;
	private final ModelMapper model;

	@Override
	public ResponseEntity<CaseWResponseDto> saveWorker(CaseWRequestDto requestdto) {
		log.info("CaseWorker registration started for email: {}", requestdto.getEmail());
		
		if(!crepository.existsByEmail(requestdto.getEmail())){
			CaseWorker caseWorker = model.map(requestdto, CaseWorker.class);
			caseWorker.setAccountstatus(String.valueOf(AccountStatus.ACTIVE));
			caseWorker.setPassword(generatePassword());
			log.info("CaseWorker registered successfully with userId: {} and email: {}");
			CaseWorker dbcaseWorker = crepository.save(caseWorker);
			CaseWResponseDto responseDto = model.map(dbcaseWorker, CaseWResponseDto.class);
			if (responseDto != null) {
				log.info("New record created succesfully...!");
				return new ResponseEntity<CaseWResponseDto>(responseDto,HttpStatus.CREATED);
			}
			log.error("Problem Occured");
			throw new ProblemOccuredException("Problem Occured");
		}
		log.error("CaseWorker with this Email-Id is aleady exists");
		throw new UserAlreadyExistsException("CaseWorker with this Email-Id is aleady exists");
	}

	private String generatePassword() {
		String uuid = UUID.randomUUID().toString().replace("-", "");
		String password = uuid.substring(0, 8) + "@" + uuid.substring(8, 12);
		log.debug("Temporary password generated"); // no actual value
		return password;
	}

	@Override
	public ResponseEntity<CaseWResponseDto> getworker(int id) {
		log.info("Fetching CaseWorker details for userId: {}", id);
		if (crepository.existsById(id)) {
			log.info("CaseWorker data fetched successfully for id: {}", id);
			CaseWorker dbcaseWorker = crepository.findById(id).get();
			CaseWResponseDto responseDto = model.map(dbcaseWorker, CaseWResponseDto.class);
			return new ResponseEntity<CaseWResponseDto>(responseDto,HttpStatus.OK);
		}
		log.warn("CaseWorker not found for userId: {}", id);
		throw new UserNotFoundException("CaseWorker not found for userID");
	}

	@Override
	public ResponseEntity<List<CaseWResponseDto>> getAllWorker() {
		log.info("Fetching all CaseWorker from database");
		List<CaseWorker> caseWorkerList = crepository.findAll();
		if (!caseWorkerList.isEmpty()) {
			log.info("Total CaseWorker fetched: {}", caseWorkerList.size());
			List<CaseWResponseDto> caseWorkerList2 = caseWorkerList.stream().map(c -> model.map(c,CaseWResponseDto.class)).collect(Collectors.toList());
			return new ResponseEntity<List<CaseWResponseDto>>(caseWorkerList2,HttpStatus.OK);
		}
		return new ResponseEntity<List<CaseWResponseDto>>(HttpStatus.NO_CONTENT);

	}

	@Override
	public ResponseEntity<String> editWorker(int id, AccountStatus status) {
		if (crepository.existsById(id)) {
			CaseWorker dbCaseWorker = crepository.findById(id).get();
			dbCaseWorker.setAccountstatus(String.valueOf(status));
			crepository.save(dbCaseWorker);
			log.info("Account status updated succesfully :{}");
			return new ResponseEntity<String>("Account status updated succesfully", HttpStatus.OK);
		}
		log.warn("Edit failed: CaseWorker not found for userId: {}", id);
		throw new UserNotFoundException("CaseWorker not found for ID");

	}

	@Override
	public ResponseEntity<String> updateWorker(int id, CaseWRequestDto requestDto) {
		if (crepository.existsById(id)) {
			CaseWorker dbworker = crepository.findById(id).get();
			model.map(requestDto, dbworker);
			crepository.save(dbworker);
			log.info("CaseWorker updated successfully for Id: {}", id);
			return new ResponseEntity<String>("Record updated successfully for given ID : + id", HttpStatus.OK);
		}
		log.warn("Delete failed: CaseWorker not found for given Id: {}", id);
		throw new UserNotFoundException("CaseWorker not found for given ID");

	}

	@Override
	public ResponseEntity<String> deleteWorker(int id) {
		log.info("Delete request received for userId: {}", id);
		if (crepository.existsById(id)) {
			crepository.deleteById(id);
			log.info("User deleted successfully for userId: {}", id);
			return new ResponseEntity<String>("Record deleted successfully for given ID :" + id, HttpStatus.OK);
		}
		log.warn("Delete failed: User not found for given Id: {}", id);
		throw new UserNotFoundException("CaseWorker not found for given ID");

	}

}
