package com.in28minutes.jpa.hibernate.learn_jpa;

import com.in28minutes.jpa.hibernate.learn_jpa.entity.Course;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.FullTimeEmployee;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.PartTimeEmployee;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Review;
import com.in28minutes.jpa.hibernate.learn_jpa.repository.CourseRepository;
import com.in28minutes.jpa.hibernate.learn_jpa.repository.EmployeeRepository;
import com.in28minutes.jpa.hibernate.learn_jpa.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class LearnJpaApplication implements CommandLineRunner {

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	private Logger logger = LoggerFactory.getLogger(getClass());

	public static void main(String[] args) {
		SpringApplication.run(LearnJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		studentRepository.saveStudentWithPassport();

//		List<Review> reviewList = new ArrayList<>();
//		reviewList.add(new Review("5", "Great hands on"));
//		reviewList.add(new Review("5","Excellent"));
//
//		courseRepository.addReviewsForCourse(10003L,reviewList);
//		studentRepository.insertStudentAndCourse();

		employeeRepository.insert(new FullTimeEmployee("Burke", new BigDecimal("10000")));
		employeeRepository.insert(new PartTimeEmployee("Derek", new BigDecimal("60")));

		logger.info("All Employees -> {}", employeeRepository.retrieveEmployees());
	}
}
