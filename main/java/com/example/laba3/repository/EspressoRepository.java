package com.example.laba3.repository;

import com.example.laba3.entity.Espresso;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspressoRepository extends CrudRepository<Espresso, Long> {
}