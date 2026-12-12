package weekendtest12122026;

import java.util.Scanner;

public class SectionC {
	private int id;
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	private String name;
	private String Department;
	private String role;

	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDepartment() {
		return Department;
	}


	public void setDepartment(String department) {
		Department = department;
	}


	public String getRole() {
		return role;
	}


	public void setRole(String role) {
		this.role = role;
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SectionC S =new SectionC();
		System.out.println("Enter the Id:");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Name:");
		String name = sc.nextLine();
		System.out.println("Enter the Department:");
		String department = sc.nextLine();
		System.out.println("Enter the Role:");
		String role = sc.nextLine();
		
		
		S.setId(id);
		S.setName(name);
		S.setDepartment(department);
		S.setRole(role);
		
		System.out.println(S.getId());
		System.out.println(S.getName());
		System.out.println(S.getDepartment());
		System.out.println(S.getRole());
	}

}
