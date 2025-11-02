package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
