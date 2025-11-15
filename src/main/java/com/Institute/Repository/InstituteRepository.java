package com.Institute.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Institute.Entity.InstituteEntity;

public interface InstituteRepository extends JpaRepository<InstituteEntity,Integer> {

}
