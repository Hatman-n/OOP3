package com.example.laba3.repository;

import com.example.laba3.entity.Tea;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeaRepository extends CrudRepository<Tea, Long> {
}