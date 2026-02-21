package com.sb.Test5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sb.Test5.model.Course;

@Repository
public interface CourseRepo extends JpaRepository<Course, Integer> {

}
