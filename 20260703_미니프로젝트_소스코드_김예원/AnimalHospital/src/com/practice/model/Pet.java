package com.practice.model;

public class Pet {
	
	private String petId;
	private String name;
	private String species;
	private int age;
	private String ownerName;
	private String phone;
	
	public Pet() {
		
	}
	
	public Pet(String petId, String name, String species, int age, String ownerName, String phone) {
		this.petId = petId;
		this.name = name;
		this.species = species;
		this.age = age;
		this.ownerName = ownerName;
		this.phone = phone;
	}

	public String getPetId() {
		return petId;
	}

	public void setPetId(String petId) {
		this.petId = petId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecies() {
		return species;
	}

	public void setSpecies(String species) {
		this.species = species;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "번호: " + petId +
                "\n이름: " + name +
                "\n종류: " + species +
                "\n나이: " + age +
                "\n보호자: " + ownerName +
                "\n연락처: " + phone;
	}
	
	
	
	

}
