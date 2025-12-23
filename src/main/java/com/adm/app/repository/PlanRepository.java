package com.adm.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adm.app.entity.Plan;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Integer>{

}
