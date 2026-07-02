package com.practice.model;

import java.time.LocalDate;

public class MedicalRecord {
	
	private String petId;
	private String visitDate;
	private String diagnosis;
	
	public MedicalRecord() {
		
	}
	
	public MedicalRecord(String petId, String diagnosis) {
		this.petId = petId;
		this.visitDate = LocalDate.now().toString();
		this.diagnosis = diagnosis;
	}

	public MedicalRecord(String petId, String visitDate, String diagnosis) {
		super();
		this.petId = petId;
		this.visitDate = visitDate;
		this.diagnosis = diagnosis;
	}

	public String getPetId() {
		return petId;
	}

	public void setPetId(String petId) {
		this.petId = petId;
	}

	public String getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}


	@Override
	public String toString() {
		return  "반려동물번호: " + petId +
                "\n방문일: " + visitDate +
                "\n진단: " + diagnosis;
	}
	
	
	

}
