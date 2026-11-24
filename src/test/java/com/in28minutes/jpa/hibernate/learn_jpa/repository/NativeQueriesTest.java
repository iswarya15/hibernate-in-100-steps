package com.in28minutes.jpa.hibernate.learn_jpa.repository;

import com.in28minutes.jpa.hibernate.learn_jpa.LearnJpaApplication;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;


@SpringBootTest(classes = LearnJpaApplication.class)
class NativeQueriesTest {

	@Autowired
	EntityManager em;

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Test
	void native_queries_basic() {
		Query query = em.createNativeQuery("SELECT * FROM COURSE_DETAILS", Course.class);
		List<Course> resultList = query.getResultList();
		logger.info("Select c from Course c -> {}",resultList);
	}

	@Test
	void native_queries_with_parameters() {
		Query query = em.createNativeQuery("SELECT * FROM COURSE_DETAILS where id = ?", Course.class);
		query.setParameter(1, 10001L);
		List<Course> resultList = query.getResultList();
		logger.info("Select c from Course c where id = :id -> {}",resultList);
	}

}
