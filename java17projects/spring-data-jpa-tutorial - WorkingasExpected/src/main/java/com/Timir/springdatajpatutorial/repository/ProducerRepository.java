package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.entity.Producer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProducerRepository extends JpaRepository<Producer,Integer> {
}
