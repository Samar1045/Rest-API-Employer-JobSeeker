package com.capgemini.training.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="employer")
public class Employer {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(name="emp_name")
	private String emp_name;
	
	@Column(name="emp_email")
	private String emp_email;
	
	@Column(name="company_name")
	private String company_name;
	
	@OneToMany(mappedBy = "employer", cascade=CascadeType.ALL)
	private List<Job> jobs;
	

	public List<Job> getJobs() {
		return jobs;
	}

	public void setJobs(List<Job> jobs) {
		this.jobs = jobs;
	}

	public int getId() {
		return id;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public String getEmail() {
		return emp_email;
	}

	public String getCompany_name() {
		return company_name;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public void setEmail(String emp_email) {
		this.emp_email = emp_email;
	}

	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}
	
	

}