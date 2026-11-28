package com.in28minutes.jpa.hibernate.learn_jpa.repository;

import com.in28minutes.jpa.hibernate.learn_jpa.entity.Course;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Passport;
import com.in28minutes.jpa.hibernate.learn_jpa.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class StudentRepository {

    @Autowired
    EntityManager em;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public Student findById(Long id){
       return em.find(Student.class, id);
    }

    public void deleteById(Long id) {
        Student student = findById(id);
        em.remove(student);
    }

    public void save(Student student) {
        if (student.getId() == null) {
//            insert
            em.persist(student);
        } else {
//            update
            em.merge(student);
        }
    }

    public void saveStudentWithPassport() {
        Passport passport = new Passport("V325");
        em.persist(passport);
        Student student = new Student("George");
        student.setPassport(passport);
        em.persist(student);
    }

    public void insertStudentAndCourse() {
        Student student = new Student("Alex");
        Course course = new Course("Kafka");


        student.addCourse(course);
        course.addStudent(student);
        em.persist(course);
        em.persist(student);
    }

}
