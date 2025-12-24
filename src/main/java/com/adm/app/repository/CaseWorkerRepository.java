package com.adm.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

import com.adm.app.entity.CaseWorker;

@Repository
public interface CaseWorkerRepository extends JpaRepository<CaseWorker, Integer> {

	boolean existsByEmail(String email);

}
