package com.example.laba3.repository;

import com.example.laba3.entity.Milk;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilkRepository extends CrudRepository<Milk, Long> {
}