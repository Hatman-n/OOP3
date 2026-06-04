package com.example.laba3.repository;

import com.example.laba3.entity.Syrup;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SyrupRepository extends CrudRepository<Syrup, Long> {
}