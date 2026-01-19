package com.example.JPADemo.repository;

import com.example.JPADemo.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPersonRepository extends JpaRepository<Person, Long> {
}
