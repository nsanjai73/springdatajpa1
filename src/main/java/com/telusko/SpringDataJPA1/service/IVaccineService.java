package com.telusko.SpringDataJPA1.service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import com.telusko.SpringDataJPA1.model.Vaccine;

public interface IVaccineService {
	
	String registerVaccineInfo(Vaccine vaccine);
	Iterable<Vaccine> registerMultipleVaccines(Iterable<Vaccine> vaccines);
	Long vaccineCount();
	Boolean checkAvailabilityVaccine(Integer id);
	Iterable<Vaccine> fetchAllVaccinesInfo();
	Iterable<Vaccine> fetchAllVaccinesBasedOnId(List<Integer> ids);
	
	Optional<Vaccine> fetchVaccineById(Integer id);
	
	//Delete Methods
	
	String removeVaccineById(Integer id);
	String removeVaccineByIds(List<Integer> ids);
	String removerVaccineByVacObj(Vaccine vac);
	
	
	
	
}
