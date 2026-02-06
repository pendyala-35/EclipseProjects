package com.stream;

public class Student {
	int studentId;
	String studentName;
	int studentRank;
	
	public Student()
	{
		
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	

	public int getStudentRank() {
		return studentRank;
	}

	public void setStudentRank(int studentRank) {
		this.studentRank = studentRank;
	}

	public Student(int studentId, String studentName,int studentRank) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentRank=studentRank;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentRank=" + studentRank
				+ "]";
	}

	
	
}
