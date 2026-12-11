package com.cdac.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    private String email;

    // Many students belong to one department (foreign key dept_id)
    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    // One student has one card (foreign key card_id)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "card_id")
    private StudentCard card;

    // Many students take many courses (join table student_course)
    @ManyToMany
    @JoinTable(name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id"))
    private Set<Course> courses = new HashSet<>();

    public Student() {}   

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public StudentCard getCard() { return card; }
    public void setCard(StudentCard card) { this.card = card; }
    public Set<Course> getCourses() { return courses; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name=" + name + ", email=" + email + "}";
    }
}
