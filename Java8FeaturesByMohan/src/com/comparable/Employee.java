package com.comparable;

public class Employee {

	int empId;
	String domain;
	String empName;
	
	public Employee() {
		
	}
    public Employee(int empid, String domain, String empName) {
		super();
		this.empId=empid;
		this.empName=empName;
		this.domain=domain;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getDomain() {
		return domain;
	}
	public void setDomain(String domain) {
		this.domain = domain;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	@Override
    public String toString() {
     return "Employee[ EmpId="+empId+", Domain= "+domain+", EmpName= "+empName+" ]";
    	}
	
	
    
}
