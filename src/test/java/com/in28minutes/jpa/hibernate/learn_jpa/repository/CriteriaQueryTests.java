package com.in28minutes.jpa.hibernate.learn_jpa.repository;

import com.in28minutes.jpa.hibernate.learn_jpa.LearnJpaApplication;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;


@SpringBootTest(classes = LearnJpaApplication.class)
class CriteriaQueryTests {

	@Autowired
	CourseRepository repository;

	@Autowired
	EntityManager em;

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Test
	public void jpql_basics() {
//		1. Use criteria builder to create a criteria query returning
//		expected result object
		CriteriaBuilder cb = em.getCriteriaBuilder();

		CriteriaQuery<Course> cq = cb.createQuery(Course.class);

//		2. Define roots for tables involved in the query
		Root<Course> courseRoot = cq.from(Course.class);

//		3. Define predicates using Criteria Builder

//		4. Add predicates to the Criteria Query

//		5. Build the TypedQuery using the entity manager and criteria query
		TypedQuery<Course> query = em.createQuery(cq.select(courseRoot));

		List<Course> courseList = query.getResultList();

		logger.info("Typed Query Courses -> {}", courseList);
	}

	@Test
	public void allCourses_having_50Steps() {
//		1. Use criteria builder to create a criteria query returning
//		expected result object
		CriteriaBuilder cb = em.getCriteriaBuilder();

		CriteriaQuery<Course> cq = cb.createQuery(Course.class);

//		2. Define roots for tables involved in the query
		Root<Course> courseRoot = cq.from(Course.class);

//		3. Define predicates using Criteria Builder
//		Predicate like50Steps = cb.like(courseRoot.get("name"), "JPA%");

		Predicate coursWithNoStudents = cb.isEmpty(courseRoot.get("students"));

//		4. Add predicates to the Criteria Query
//		cq.where(like50Steps);

		cq.where(coursWithNoStudents);
//		5. Build the TypedQuery using the entity manager and criteria query
		TypedQuery<Course> query = em.createQuery(cq.select(courseRoot));

		List<Course> courseList = query.getResultList();

		logger.info("Typed Query Courses -> {}", courseList);
	}

	@Test
	public void allCourses_having_Students() {
//		1. Use criteria builder to create a criteria query returning
//		expected result object
		CriteriaBuilder cb = em.getCriteriaBuilder();

		CriteriaQuery<Course> cq = cb.createQuery(Course.class);

//		2. Define roots for tables involved in the query
		Root<Course> courseRoot = cq.from(Course.class);

//		3. Define predicates using Criteria Builder
		Join<Object, Object> join = courseRoot.join("students");

//		4. Add predicates to the Criteria Query

//		5. Build the TypedQuery using the entity manager and criteria query
		TypedQuery<Course> query = em.createQuery(cq.select(courseRoot));

		List<Course> courseList = query.getResultList();

		logger.info("Typed Query Courses -> {}", courseList);
	}

}
