package com.sb.Test5.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sb.Test5.model.Course;
import com.sb.Test5.service.CourseService;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {
	
	@Autowired
	CourseService service;
	
	@GetMapping("/course")
	public List<Course> getAllCourses(){
		return service.getAllCourses();
	}
	
	@PostMapping("/course/add")
	public String addCourse(@RequestParam("course_id") int id, 
			@RequestParam("course_name") String name,
			@RequestParam("course_duration") String duration,
			@RequestParam("course_trainer") String trainer) {
		
		Course course=new Course(id,name,duration,trainer);
		service.addCourse(course);
		return "Course Added successfull";
	}

}
