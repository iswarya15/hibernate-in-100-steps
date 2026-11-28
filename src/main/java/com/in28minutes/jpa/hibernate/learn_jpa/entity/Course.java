package com.in28minutes.jpa.hibernate.learn_jpa.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="course_details")
@NamedQueries(value = {
        @NamedQuery(name="query_get_all_courses", query = "select c from Course c"),
        @NamedQuery(name="query_get_100_step_courses", query="Select c from Course c where name like '%100 steps'")
})

public class Course {

    @Id
    @GeneratedValue
    private Long id;

    @Column(name="fullname", nullable = false)
    private String name;

    @UpdateTimestamp
    private LocalDate lastUpdatedDate;

    @CreationTimestamp
    private LocalDate createdDate;

    @OneToMany(mappedBy = "course")
    private List<Review> reviews = new ArrayList<>();

    @ManyToMany(mappedBy = "courses") // 👈 Must use mappedBy so Hibernate doesn't create a 2nd join table!
    private List<Student> students = new ArrayList<>();

    protected Course() {

    }

    public Course(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        this.reviews.add(review);
    }

    public void removeReview(Review review) {
        this.reviews.remove(review);
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
