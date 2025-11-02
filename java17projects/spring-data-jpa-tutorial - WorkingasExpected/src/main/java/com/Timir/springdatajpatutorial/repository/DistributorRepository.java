package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.entity.Distributor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistributorRepository extends JpaRepository<Distributor,Integer> {
}
