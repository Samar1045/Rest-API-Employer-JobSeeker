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
@Table(name="jobseeker")
public class JobSeeker {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(name="js_name")
	private String js_name;
	
	@Column(name="js_email")
	private String js_email;
	
	@Column(name="js_skills")
	private String js_skills;
	
	@Column(name="js_experience")
	private String js_experience;
	
	@OneToMany(mappedBy = "js", cascade = CascadeType.ALL)
	private List<Application> applications;

	public int getId() {
		return id;
	}

	public String getJs_name() {
		return js_name;
	}

	public String getJs_email() {
		return js_email;
	}

	public String getJs_skills() {
		return js_skills;
	}

	public String getJs_experience() {
		return js_experience;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setJs_name(String js_name) {
		this.js_name = js_name;
	}

	public void setJs_email(String js_email) {
		this.js_email = js_email;
	}

	public void setJs_skills(String js_skills) {
		this.js_skills = js_skills;
	}

	public void setJs_experience(String js_experience) {
		this.js_experience = js_experience;
	}

	
	
}