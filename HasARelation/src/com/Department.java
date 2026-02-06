package com;

public class Department {
	
	private String name;
	
	private int countOfStudents;
	
	private Professor Professor;
	
	public Department() {
		
	}
	public Department(String name,int countOfStudensts,Professor professor) {
		this.countOfStudents=countOfStudensts;
		this.name=name;
		this.Professor=professor;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getCountOfStudents() {
		return countOfStudents;
	}
	public void setCountOfStudents(int countOfStudents) {
		this.countOfStudents = countOfStudents;
	}
	public Professor getProfessor() {
		return Professor;
	}
	public void setProfessor(Professor professor) {
		Professor = professor;
	}
	@Override
	public String toString() {
		return "Department [name=" + name + ", countOfStudents=" + countOfStudents + ", Professor=" + Professor + "]";
	}
	

}
