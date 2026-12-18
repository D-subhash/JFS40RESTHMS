package com.hms.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hms.entity.Patient;
import com.hms.service.PatientService;
@RestController
public class PatientController {
	private PatientService service;

	public PatientController(PatientService service) {
		super();
		this.service = service;
	}
	@PostMapping
	public ResponseEntity<?> savePatient(@RequestBody Patient patient) {
		Patient obj = service.savePatient(patient);
		if(obj != null) {
			return new ResponseEntity<>("Patient saved successfully..",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Error in registering the patient..",HttpStatus.BAD_REQUEST);
		}
	}
	@GetMapping
	public ResponseEntity<?> fetchAllData(){
		List<Patient> pList = service.fetchAllData();
		if(pList.isEmpty()) {
			return new ResponseEntity<>("No data Found..",HttpStatus.NO_CONTENT);
		}else {
			return new ResponseEntity<>(pList,HttpStatus.FOUND);
		}
	}
	@GetMapping("{id}")
	public ResponseEntity<?> searchPatient(@PathVariable Integer id) {
		Patient obj = service.searchPatient(id);
		if(obj.getId() != null) {
			return new ResponseEntity<>(obj,HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("Invalid id..",HttpStatus.NOT_FOUND);
		}
	}
	@PutMapping
	public ResponseEntity<?> updatePatient(@RequestBody Patient patient) {
		Patient obj = service.searchPatient(patient.getId());
		if(obj.getId() != null) {
			service.savePatient(patient);
			return new ResponseEntity<>("Patient Updated successfully...",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Invalid id...",HttpStatus.NOT_FOUND);
		}
	}
	@DeleteMapping("{id}")
	public ResponseEntity<?> deletePatient(@PathVariable Integer id) {
		Patient obj = service.searchPatient(id);
		if(obj.getId() != null) {
			service.deletePatient(id);
			return new ResponseEntity<>("Patient deleted successfully..",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Invalid id..",HttpStatus.NOT_FOUND);
		}
	}
}
