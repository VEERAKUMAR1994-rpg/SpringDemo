package com.sb.Test5.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.Test5.model.Course;
import com.sb.Test5.repository.CourseRepo;

@Service
public class CourseService {
	
	@Autowired
	CourseRepo repo;

	public List<Course> getAllCourses() {
		return repo.findAll();
	}

	public void addCourse(Course course) {
		repo.save(course);
		
	}

}
