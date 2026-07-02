package com.practice.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.practice.controller.HospitalController;
import com.practice.model.MedicalRecord;
import com.practice.model.Pet;

public class HospitalView {

	private Scanner sc = new Scanner(System.in);
	private HospitalController hc = new HospitalController();

	public void mainMenu() {
		hc.fileOpen();

		while (true) {
			try {
				System.out.println("=============================");
				System.out.println("        동물병원 관리 시스템");
				System.out.println("=============================");
				System.out.println("1. 반려동물 등록");
				System.out.println("2. 반려동물 전체조회");
				System.out.println("3. 반려동물 검색");
				System.out.println("4. 데이터 저장");
				System.out.println("0. 프로그램 종료");
				System.out.print("\n메뉴 번호 입력 : ");

				int menu = sc.nextInt();
				sc.nextLine();

				switch (menu) {
				case 1:
					addPet();
					pause();
					break;
				case 2:
					printAll();
					pause();
					break;
				case 3:
					searchPet();
					pause();
					break;
				case 4:
					int result = hc.fileSave();

					if (result == 1) {
						System.out.println("\n========== 데이터 저장 완료 ==========");
						System.out.println("저장 위치 : pet.txt / record.txt");
						System.out.println("====================================");
					} else {
						System.out.println("\n데이터 저장 실패");
					}
					pause();
					break;
				case 0:
					hc.fileSave();
					System.out.println("\n프로그램을 종료합니다.");
					return;
				default:
					System.out.println("\n잘못 입력하셨습니다.\n");
				}

			} catch (InputMismatchException e) {
				System.out.println("\n잘못 입력하셨습니다.\n");
				sc.nextLine();
			}
		}
	}

	public void addPet() {
		System.out.println("\n****** 반려동물 등록 ******");

		System.out.print("이름 : ");
		String name = sc.nextLine();

		String species = inputSpecies();

		int age = inputAge("나이 : ");

		System.out.print("보호자 이름 : ");
		String ownerName = sc.nextLine();

		System.out.print("연락처 : ");
		String phone = sc.nextLine();

		String petId = hc.createPetId(species);
		Pet pet = new Pet(petId, name, species, age, ownerName, phone);

		int result = hc.addPet(pet);

		if (result == 1) {
			System.out.println("\n========== 반려동물 등록 완료 ==========");
			System.out.println("자동 부여된 반려동물 번호 : " + petId);
			System.out.println(pet);
			System.out.println("====================================");
		} else {
			System.out.println("\n등록 실패");
		}
	}

	public String inputSpecies() {
		while (true) {
			System.out.print("종류(고양이/강아지/기타) : ");
			String species = sc.nextLine();

			if (species.equals("고양이") || species.equals("강아지") || species.equals("기타")) {
				return species;
			} else {
				System.out.println("\n잘못 입력하셨습니다.\n");
			}
		}
	}

	public int inputAge(String message) {
		while (true) {
			try {
				System.out.print(message);
				int age = sc.nextInt();
				sc.nextLine();
				return age;
			} catch (InputMismatchException e) {
				System.out.println("\n잘못 입력하셨습니다.\n");
				sc.nextLine();
			}
		}
	}

	public void printAll() {
		System.out.println("\n========== 반려동물 전체 조회 ==========");

		List<Pet> list = hc.printAll();

		if (list.isEmpty()) {
			System.out.println("\n등록된 반려동물이 없습니다.");
		} else {
			for (Pet p : list) {
				System.out.println(p);
				System.out.println("====================================");
			}
		}
	}

	public void searchPet() {
		System.out.println("\n****** 반려동물 검색 ******");

		System.out.print("검색할 이름 : ");
		String name = sc.nextLine();

		List<Pet> result = hc.searchPetByName(name);

		if (result.isEmpty()) {
			System.out.println("\n검색 결과가 없습니다.");
			return;
		}

		System.out.println("\n========== 검색 결과 ==========");
		for (Pet p : result) {
			System.out.println(p);
			System.out.println("====================================");
		}

		String petId = inputPetId();

		Pet selectedPet = hc.searchPetById(petId);
		
		if (petId == null) {
			return;
		}

		System.out.println("\n[선택된 반려동물]");
		System.out.println(selectedPet);

		selectPetMenu(petId);
	}

	public String inputPetId() {
		while (true) {
			System.out.println("\n작업할 반려동물 번호를 입력하세요.");
			System.out.print("메인메뉴로 돌아가려면 0 입력 : ");
			String petId = sc.nextLine();

			if (petId.equals("0")) {
				return null;
			}

			Pet selectedPet = hc.searchPetById(petId);

			if (selectedPet != null) {
				return petId;
			} else {
				System.out.println("\n해당 번호의 반려동물이 없습니다.");
			}
		}
	}

	public void selectPetMenu(String petId) {
		while (true) {
			try {
				System.out.println("\n1. 진료기록 등록");
				System.out.println("2. 진료기록 조회");
				System.out.println("3. 정보 수정");
				System.out.println("4. 정보 삭제");
				System.out.println("0. 메인메뉴");
				System.out.print("\n메뉴 번호 입력 : ");

				int menu = sc.nextInt();
				sc.nextLine();

				switch (menu) {
				case 1:
					addRecord(petId);
					return;
				case 2:
					searchRecord(petId);
					return;
				case 3:
					setPet(petId);
					return;
				case 4:
					removePet(petId);
					return;
				case 0:
					return;
				default:
					System.out.println("\n잘못 입력하셨습니다.");
				}

			} catch (InputMismatchException e) {
				System.out.println("\n잘못 입력하셨습니다.");
				sc.nextLine();
			}
		}
	}

	public void searchRecord(String petId) {
		System.out.println("\n****** 진료기록 조회 ******");

		List<MedicalRecord> result = hc.searchRecord(petId);

		if (result.isEmpty()) {
			System.out.println("\n진료기록이 없습니다.");
		} else {
			for (MedicalRecord mr : result) {
				System.out.println("----------------------------");
				System.out.println(mr);
				System.out.println("====================================");
			}
		}
	}

	public void setPet(String petId) {
		System.out.println("\n****** 반려동물 정보 수정 ******");

		Pet oldPet = hc.searchPetById(petId);

		if (oldPet == null) {
			System.out.println("\n수정 실패");
			return;
		}

		System.out.print("새 이름 : ");
		String name = sc.nextLine();

		int age = inputAge("새 나이 : ");

		System.out.print("새 보호자 이름 : ");
		String ownerName = sc.nextLine();

		System.out.print("새 연락처 : ");
		String phone = sc.nextLine();

		Pet newPet = new Pet(petId, name, oldPet.getSpecies(), age, ownerName, phone);

		Pet result = hc.setPet(petId, newPet);

		if (result != null) {
			System.out.println("\n========== 반려동물 정보 수정 완료 ==========");
			System.out.println("수정 전");
			System.out.println(oldPet);

			System.out.println();

			System.out.println("수정 후");
			System.out.println(newPet);
			System.out.println("=========================================");
		} else {
			System.out.println("\n수정 실패");
		}
	}

	public void removePet(String petId) {
		System.out.println("\n****** 반려동물 삭제 ******");

		Pet removedPet = hc.removePet(petId);

		if (removedPet != null) {
			System.out.println("\n========== 반려동물 삭제 완료 ==========");
			System.out.println(removedPet);
			System.out.println("====================================");
		} else {
			System.out.println("\n삭제 실패");
		}
	}

	public void addRecord(String petId) {
		System.out.println("\n****** 진료기록 등록 ******");

		System.out.print("진단내용 : ");
		String diagnosis = sc.nextLine();

		MedicalRecord record = new MedicalRecord(petId, diagnosis);

		int result = hc.addRecord(record);

		if (result == 1) {
			System.out.println("\n========== 진료기록 등록 완료 ==========");
			System.out.println(record);
			System.out.println("=======================================");
		} else {
			System.out.println("\n등록된 반려동물 번호가 아닙니다.");
		}
	}

	private void pause() {
		System.out.println("\n>> 엔터를 누르면 메인메뉴로 돌아갑니다.");
		sc.nextLine();
	}
}