package com.example.laba3.repository;

import com.example.laba3.entity.TeaType;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeaTypeRepository extends CrudRepository<TeaType, Long> {
}