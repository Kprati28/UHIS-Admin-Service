package com.adm.app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.adm.app.dto.PlanRequestDto;
import com.adm.app.dto.PlanResponseDto;
import com.adm.app.entity.Plan;
import com.adm.app.enums.AccountStatus;
import com.adm.app.exception.PlanAlreadyExistsException;
import com.adm.app.exception.PlanNotFoundException;
import com.adm.app.repository.PlanRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

	private final PlanRepository prepository;

	private final ModelMapper model;

	@Override
	public ResponseEntity<PlanResponseDto> savePlan(PlanRequestDto requestdto) {
		log.info("Plan registration started for "+requestdto.getPlanName());
		Plan plan = model.map(requestdto, Plan.class);
		if (plan != null) {
			Plan dbplan = prepository.save(plan);
			PlanResponseDto responseDto = model.map(dbplan,PlanResponseDto.class);
			log.info("New record created succesfully...!");
			return new ResponseEntity<PlanResponseDto>(responseDto,HttpStatus.CREATED);
		}
		throw new PlanAlreadyExistsException("This Plan already exists");
	}

	@Override
	public ResponseEntity<PlanResponseDto> getplan(int id) {
		log.info("Fetching plan details for Id: {}", id);
		if(prepository.existsById(id)) {
			Plan dbplan = prepository.findById(id).get();
			PlanResponseDto responseDto = model.map(dbplan,PlanResponseDto.class);
			log.info("Plan data fetched successfully for id: {}", id);
			return new ResponseEntity<PlanResponseDto>(responseDto,HttpStatus.OK);
		}
		log.warn("Data fetch failed: Plan not found");
		throw new PlanNotFoundException("Plan not found for given ID");
	}

	@Override
	public ResponseEntity<List<PlanResponseDto>> getAllPlans() {
		log.info("Fetching all Plans from database");
		List<Plan> list = prepository.findAll();
		if(!list.isEmpty()) {
			log.info("Total Plans fetched: {}", list.size());
			List<PlanResponseDto> Plist2 = list.stream().map(p -> model.map(p,PlanResponseDto.class)).collect(Collectors.toList());
			return new ResponseEntity<List<PlanResponseDto>>(Plist2,HttpStatus.OK);
		}
		return new ResponseEntity<List<PlanResponseDto>>(HttpStatus.NO_CONTENT);
	}

	@Override
	public ResponseEntity<String> editplan(AccountStatus status, int id) {
		if(prepository.existsById(id)) {
			Plan dbplan = prepository.findById(id).get();
			dbplan.setAccountstatus(String.valueOf(status));
			prepository.save(dbplan);
			log.info("Account status updated succesfully :{}");
			return new ResponseEntity<String>("Account status updated succesfully", HttpStatus.OK);
		}
		log.warn("Edit failed: Plan not found");
		throw new PlanNotFoundException("Plan not found for given ID");
	}
	
	@Override
	public ResponseEntity<String> updateplan(PlanRequestDto requestdto, int id) {
		if(prepository.existsById(id)) {
			Plan dbplan = prepository.findById(id).get();
			model.map(requestdto,dbplan);
			prepository.save(dbplan);
			log.info("Plan status updated successfully for Id: {}", id);
			return new ResponseEntity<String>("",HttpStatus.OK);
		}
		log.warn("Update failed: Plan not found");
		throw new PlanNotFoundException("Plan not found for given ID");
		
	}
 
	@Override
	public ResponseEntity<String> deletePlan(int id) {
		log.info("Delete request received for Id: {}", id);
	    if(prepository.existsById(id)) {
	    	prepository.deleteById(id);
	    	return new ResponseEntity<String>("Record Deleted Successfully for given Id "+id,HttpStatus.OK);
	    }
	    log.warn("Delete failed: Plan not found");
		throw new PlanNotFoundException("Plan not found for given ID");
	}

}
