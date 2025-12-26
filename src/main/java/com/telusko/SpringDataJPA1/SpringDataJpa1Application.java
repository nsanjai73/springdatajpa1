package com.telusko.SpringDataJPA1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telusko.SpringDataJPA1.model.Vaccine;
import com.telusko.SpringDataJPA1.service.VaccineService;

@SpringBootApplication
public class SpringDataJpa1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringDataJpa1Application.class, args);
		
		VaccineService service = container.getBean(VaccineService.class);
		
//		String status = service.registerVaccineInfo(new Vaccine("CoVaxin","BharatBit",34344.5));
//		System.out.println(status);
//		
//		
		List<Vaccine> vacList = new ArrayList<>();
		vacList.add(new Vaccine("CoVaxin","BharatBit",34344.5));
		vacList.add(new Vaccine("CovidSheild","AstraZenica",45364.5));
		vacList.add(new Vaccine("SpikeVax","Moderna",24345.5));
		vacList.add(new Vaccine("Java","Telusko",74344.5));
		vacList.add(new Vaccine("AI","Telusko",63344.5));
		
		service.registerMultipleVaccines(vacList).forEach(v->System.out.println(v));
		
//		Long count = service.vaccineCount();
//		System.out.println("Total Vaccine Count is : " + count);
//		
//		int id=4;
//		Boolean msg = service.checkAvailabilityVaccine(id);
//		if(msg) {
//			System.out.println("Vaccine is avaiable for the given id " + id);
//		}
//		else
//			System.out.println("Vaccine is not avaiable for the given id " + id);
//		
//		
//		service.fetchAllVaccinesInfo().forEach(v->System.out.println(v));
//		
//		
//		List<Integer> ids = Arrays.asList(2,3,4,5);
//		
//		Iterable<Vaccine> vaclist = service.fetchAllVaccinesBasedOnId(ids);
//		for(Vaccine v : vaclist) {
//			System.out.println(v);
//		}
//		
//		Optional<Vaccine> opt = service.fetchVaccineById(10);
//		if(opt.isPresent()) {
//			System.out.println(opt.get());
//		}
//		else {
//			System.out.println("No vaccine is available with the given id");
//		}
		
//		String msg1 = service.removeVaccineById(5);
//		System.out.println(msg1);
//		
//		List<Integer> ids = Arrays.asList(4,5,6,7,8);
//		String status = service.removeVaccineByIds(ids);
//		System.out.println(status);
		
//		Vaccine v1 = new Vaccine();
//		v1.setId(1);
//		v1.setVaccineName("CoVaxin");
//		v1.setVaccineCompany("BharatBit");
//		v1.setCost(34344.5);
//		
//		String msg = service.removerVaccineByVacObj(v1);
//		System.out.println(msg);
		
		
		
	}

}
