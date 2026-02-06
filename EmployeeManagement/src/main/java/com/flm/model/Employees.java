package com.flm.model;

public class Employees {
	private int empId;
	private String name;
	private int age;
	private String email;
	private String phone_num;
	private double salary;
	
	public Employees() {
		
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone_num() {
		return phone_num;
	}

	public void setPhone_num(String phone_num) {
		this.phone_num = phone_num;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public Employees(int empId, String name, int age, String email, String phone_num, double salary) {
		super();
		this.empId = empId;
		this.name = name;
		this.age = age;
		this.email = email;
		this.phone_num = phone_num;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employees [empId=" + empId + ", name=" + name + ", age=" + age + ", email=" + email + ", phone_num="
				+ phone_num + ", salary=" + salary + "]";
	}
	

}
