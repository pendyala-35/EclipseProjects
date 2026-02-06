package com;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employee {
	private int empId;
	private List<String> skills;
	private Set<String>  skill;
	private Map<Integer, String> hobbies;
	
	public Employee() {
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	

	public Set<String> getSkill() {
		return skill;
	}

	public void setSkill(Set<String> skill) {
		this.skill = skill;
	}

	public Map<Integer, String> getHobbies() {
		return hobbies;
	}

	public void setHobbies(Map<Integer, String> hobbies) {
		this.hobbies = hobbies;
	}

	public Employee(int empId, List<String> skills) {
		super();
		this.empId = empId;
		this.skills = skills;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", skills=" + skills + ", skill=" + skill + ", hobbies=" + hobbies + "]";
	}

	
	}
	

