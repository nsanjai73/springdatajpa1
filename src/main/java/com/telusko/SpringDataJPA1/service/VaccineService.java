package com.telusko.SpringDataJPA1.service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.SpringDataJPA1.model.Vaccine;
import com.telusko.SpringDataJPA1.repo.IVaccineRepo;

@Service
public class VaccineService implements IVaccineService {
	
	@Autowired
	private IVaccineRepo repo;
	
	@Override
	public String registerVaccineInfo(Vaccine vaccine) {
		
		Vaccine vac = repo.save(vaccine);
		return "Vaccine Info is saved in database with id " + vac.getId();
		
	}

	@Override
	public Iterable<Vaccine> registerMultipleVaccines(Iterable<Vaccine> vaccines) {
		
		return repo.saveAll(vaccines);
	}

	@Override
	public Long vaccineCount() {
		return repo.count();
	}

	@Override
	public Boolean checkAvailabilityVaccine(Integer id) {
		return repo.existsById(id);
	}

	@Override
	public Iterable<Vaccine> fetchAllVaccinesInfo() {
		return repo.findAll();
	}

	@Override
	public Iterable<Vaccine> fetchAllVaccinesBasedOnId(List<Integer> ids) {
		return repo.findAllById(ids);
	}

	@Override
	public Optional<Vaccine> fetchVaccineById(Integer id) {
		Optional<Vaccine> optional = repo.findById(id);
		return optional;
	}

	@Override
	public String removeVaccineById(Integer id) {
		Optional<Vaccine> optional = repo.findById(id);
		if(optional.isPresent()) {
			repo.deleteById(id);
			return "Vaccine info with id :" +id + " is deleted";
		}
		
		return "There is no Vaccine info available with the id : " + id ;
	}

	@Override
	public String removeVaccineByIds(List<Integer> ids) {
		List<Vaccine> vaccines = (List<Vaccine>) repo.findAllById(ids);
		int dbCount = vaccines.size();
//		int clientCount = ids.size();
//		if(dbCount==clientCount) {
//			repo.deleteAllById(ids);
//			return "Vaccine info deleted for the given ids";
//		}
//		
//		return "Failed to delete Vaccine info";
		
		if(dbCount>0) {
			repo.deleteAllById(ids);
			return "Vaccine info deleted for the given ids";
		}
		return "Failed to delete Vaccine info";	
	}

	@Override
	public String removerVaccineByVacObj(Vaccine vac) {
		boolean status = repo.existsById(vac.getId());
		if(status) {
			repo.delete(vac);
			return "Vaccine info is deleted for the given Vaccine Object";
		}
		return "Failed to delete";
	}

}
