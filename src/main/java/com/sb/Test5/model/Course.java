package com.sb.Test5.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Course {
	
	@Id
	private int course_id;
	private String course_name;
	private String course_duration;
	private String course_trainer;
	public int getCourse_id() {
		return course_id;
	}
	public void setCourse_id(int course_id) {
		this.course_id = course_id;
	}
	public String getCourse_name() {
		return course_name;
	}
	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}
	public String getCourse_duration() {
		return course_duration;
	}
	public void setCourse_duration(String course_duration) {
		this.course_duration = course_duration;
	}
	public String getCourse_trainer() {
		return course_trainer;
	}
	public void setCourse_trainer(String course_trainer) {
		this.course_trainer = course_trainer;
	}
	public Course(int course_id, String course_name, String course_duration, String course_trainer) {
		super();
		this.course_id = course_id;
		this.course_name = course_name;
		this.course_duration = course_duration;
		this.course_trainer = course_trainer;
	}
	public Course() {
		super();
	}
	
	

}
