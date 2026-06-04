
package com.example.laba3.repository;

import com.example.laba3.entity.Strength;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StrengthRepository extends CrudRepository<Strength, Long> {
}