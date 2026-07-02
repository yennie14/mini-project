package com.practice.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.practice.model.MedicalRecord;
import com.practice.model.Pet;

public class HospitalController {
	
	private List<Pet> petList = new ArrayList<>();
	private List<MedicalRecord> recordList = new ArrayList<>();
	
	private final String PET_FILE = "pet.txt";
	private final String RECORD_FILE = "record.txt";
	
	// 반려동물 번호 생성
	public String createPetId(String species) {
        int count = 0;
        String code = "";

        for (Pet p : petList) {
            if (p.getSpecies().equals(species)) {
                count++;
            }
        }

        count++;

        if (species.equals("고양이")) {
            code = "C";
        } else if (species.equals("강아지")) {
            code = "D";
        } else {
            code = "E";
        }

        if (count < 10) {
            return code + "00" + count;
        } else if (count < 100) {
            return code + "0" + count;
        } else {
            return code + count;
        }
    }
	
	// 반려동물 등록
	public int addPet(Pet pet) {
		petList.add(pet);
		return 1;
	}
	
	// 전체 조회
	public List<Pet> printAll(){
		return petList;
	}
	
	// 반려동물 검색 => 이름
	public List<Pet> searchPetByName(String name) {
        List<Pet> result = new ArrayList<>();

        for (Pet p : petList) {
            if (p.getName().equals(name)) {
                result.add(p);
            }
        }

        return result;
    }
	
	// 반려동물 검색 => 반려동물 번호
    public Pet searchPetById(String petId) {
        for (Pet p : petList) {
            if (p.getPetId().equals(petId)) {
                return p;
            }
        }

        return null;
    }
	
	// 반려동물 정보 수정
	public Pet setPet(String petId, Pet pet) {
		for (int i = 0; i < petList.size(); i++) {
            if (petList.get(i).getPetId().equals(petId)) {
                return petList.set(i, pet);
            }
		}
		
		return null;
	}
	
	// 반려동물 정보 삭제
	public Pet removePet(String petId) {
		for (int i = 0; i < petList.size(); i++) {
            if (petList.get(i).getPetId().equals(petId)) {
                return petList.remove(i);
            }
        }

        return null;
	}
	
	// 진료기록 등록
	public int addRecord(MedicalRecord record){
		 if (searchPetById(record.getPetId()) == null) {
	            return 0;
	        }

	        recordList.add(record);
	        return 1;
	}
	
	// 진료기록 조회
	public List<MedicalRecord> searchRecord(String petId) {
		List<MedicalRecord> result = new ArrayList<>();

        for (MedicalRecord mr : recordList) {
            if (mr.getPetId().equals(petId)) {
                result.add(mr);
            }
        }

        return result;
	}
	
	// 반려동물 정보, 진료기록 저장
	public int fileSave() {
		try (
	            BufferedWriter petBw = new BufferedWriter(new FileWriter(PET_FILE));
	            BufferedWriter recordBw = new BufferedWriter(new FileWriter(RECORD_FILE))
	        ) {
	            for (Pet p : petList) {
	                String data = p.getPetId() + "/" +
	                              p.getName() + "/" +
	                              p.getSpecies() + "/" +
	                              p.getAge() + "/" +
	                              p.getOwnerName() + "/" +
	                              p.getPhone();

	                petBw.write(data);
	                petBw.newLine();
	            }

	            for (MedicalRecord mr : recordList) {
	                String data = mr.getPetId() + "/" +
	                              mr.getVisitDate() + "/" +
	                              mr.getDiagnosis();

	                recordBw.write(data);
	                recordBw.newLine();
	            }

	            return 1;

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return 0;
	}
	
	
	// 반려동물 정보, 진료기록 불러오기
	public int fileOpen() {
		File petFile = new File(PET_FILE);
        File recordFile = new File(RECORD_FILE);

        petList.clear();
        recordList.clear();

        if (petFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(PET_FILE))) {
                String line;

                while ((line = br.readLine()) != null) {
                    String[] data = line.split("/");

                    if (data.length == 6) {
                        Pet pet = new Pet(
                                data[0],
                                data[1],
                                data[2],
                                Integer.parseInt(data[3]),
                                data[4],
                                data[5]
                        );

                        petList.add(pet);
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
                return 0;
            }
        }

        if (recordFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(RECORD_FILE))) {
                String line;

                while ((line = br.readLine()) != null) {
                    String[] data = line.split("/");

                    if (data.length == 3) {
                        MedicalRecord mr = new MedicalRecord(
                                data[0],
                                data[1],
                                data[2]
                        );

                        recordList.add(mr);
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
                return 0;
            }
        }

        return 1;
	}

}









