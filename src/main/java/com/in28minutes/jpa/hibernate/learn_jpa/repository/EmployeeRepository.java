package com.in28minutes.jpa.hibernate.learn_jpa.repository;

import com.in28minutes.jpa.hibernate.learn_jpa.entity.Course;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Employee;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Review;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class EmployeeRepository {

    @Autowired
    EntityManager em;


    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public List<Employee> retrieveEmployees() {
        return em.createQuery("select e from Employee e", Employee.class)
                .getResultList();
    }


    public void insert(Employee employee) {
        em.persist(employee);
    }


}
