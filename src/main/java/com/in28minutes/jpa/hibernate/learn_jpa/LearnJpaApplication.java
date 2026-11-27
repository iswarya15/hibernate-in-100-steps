package com.in28minutes.jpa.hibernate.learn_jpa;

import com.in28minutes.jpa.hibernate.learn_jpa.entity.Course;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Review;
import com.in28minutes.jpa.hibernate.learn_jpa.repository.CourseRepository;
import com.in28minutes.jpa.hibernate.learn_jpa.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class LearnJpaApplication implements CommandLineRunner {

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private StudentRepository studentRepository;

	private Logger logger = LoggerFactory.getLogger(getClass());

	public static void main(String[] args) {
		SpringApplication.run(LearnJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		studentRepository.saveStudentWithPassport();

		List<Review> reviewList = new ArrayList<>();
		reviewList.add(new Review("5", "Great hands on"));
		reviewList.add(new Review("5","Excellent"));

		courseRepository.addReviewsForCourse(10003L,reviewList);
	}
}
