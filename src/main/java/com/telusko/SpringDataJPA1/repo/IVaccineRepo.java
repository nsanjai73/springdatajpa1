package com.telusko.SpringDataJPA1.repo;

import org.springframework.data.repository.CrudRepository;

import com.telusko.SpringDataJPA1.model.Vaccine;

public interface IVaccineRepo extends CrudRepository<Vaccine, Integer> {

}
