package com.ninza.hrm.api.pojoclasses;

public class EmployeePojo {

	private String desigantion;
	private String dob;
	private String email;
	private String empName;
	private int experience;
	private String mobileNo;
	private String project;
	private String role;
	private String username;
	
  private EmployeePojo() {
		
	}
	
	public EmployeePojo(String desigantion, String dob, String email, String empName,int experience, String mobileNo, String project,
			String role, String username) {
		super();
		this.desigantion = desigantion;
		this.dob = dob;
		this.email = email;
		this.empName=empName;
		this.experience = experience;
		this.mobileNo = mobileNo;
		this.project = project;
		this.role = role;
		this.username = username;
		
		
	}

	public String getDesigantion() {
		return desigantion;
	}

	public void setDesigantion(String desigantion) {
		this.desigantion = desigantion;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}  

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getProject() {
		return project;
	}

	public void setProject(String project) {
		this.project = project;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}  
}
	

