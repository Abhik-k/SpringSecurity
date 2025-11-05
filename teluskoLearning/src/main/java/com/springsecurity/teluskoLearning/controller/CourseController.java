package com.springsecurity.teluskoLearning.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springsecurity.teluskoLearning.entity.Course;

@RestController
public class CourseController {
	
	private List<Course> courseList = new ArrayList<>(List.of(
			new Course(1,"English"),
			new Course(2, "Math"),
			new Course(3, "Bio")));
	
	
	@GetMapping("/course")
	public List<Course> getAllCourse(){
		return courseList;
	}
	
	@PostMapping("/course")
	public Course addCourse(@RequestBody Course course) {
		courseList.add(course);
		return course;
	}
}
