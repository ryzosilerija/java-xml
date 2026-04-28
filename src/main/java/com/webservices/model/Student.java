package com.webservices.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

/**
 * Represents a Student with personal information and a list of enrolled subjects.
 * This is the root object for XML marshaling/unmarshaling.
 * 
 * @author PI24SN
 * @version 1.0
 */
@XmlRootElement(name = "student")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Student", propOrder = {
    "studentId",
    "name",
    "email",
    "age",
    "gpa",
    "isActive",
    "subjects"
})
public class Student {

    @XmlElement(required = true)
    private String studentId;
    
    @XmlElement(required = true)
    private String name;
    
    @XmlElement(required = true)
    private String email;
    
    @XmlElement(required = true)
    private int age;
    
    @XmlElement(required = true)
    private float gpa;
    
    @XmlElement(required = true)
    private boolean isActive;

    @XmlElementWrapper(name = "subjects")
    @XmlElement(name = "subject")
    private List<Subject> subjects;

    /**
     * Default constructor required for JAXB.
     */
    public Student() {
        this.subjects = new ArrayList<>();
    }

    /**
     * Parameterized constructor for creating Student instances.
     * 
     * @param studentId unique student identifier
     * @param name student's full name
     * @param email student's email address
     * @param age student's age
     * @param gpa student's grade point average
     * @param isActive whether the student is currently active
     */
    public Student(String studentId, String name, String email, int age, float gpa, boolean isActive) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.age = age;
        this.gpa = gpa;
        this.isActive = isActive;
        this.subjects = new ArrayList<>();
    }

    /**
     * Adds a subject to the student's list of subjects.
     * 
     * @param subject the subject to add
     */
    public void addSubject(Subject subject) {
        this.subjects.add(subject);
    }

    // Getters and Setters

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public float getGpa() {
        return gpa;
    }

    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', age=%d, gpa=%.2f, active=%s, subjects=%d}",
                studentId, name, email, age, gpa, isActive, subjects.size());
    }
}