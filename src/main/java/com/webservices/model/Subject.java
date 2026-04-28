package com.webservices.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

/**
 * Represents a Subject with name, grade, credits, and semester.
 * This is a dependent object that belongs to a Student.
 * 
 * @author PI24SN
 * @version 1.0
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Subject", propOrder = {
    "subjectName",
    "grade",
    "credits",
    "semester"
})
public class Subject {

    @XmlElement(required = true)
    private String subjectName;
    
    @XmlElement(required = true)
    private String grade;
    
    @XmlElement(required = true)
    private int credits;
    
    @XmlElement(required = true)
    private int semester;

    /**
     * Default constructor required for JAXB.
     */
    public Subject() {
    }

    /**
     * Parameterized constructor for creating Subject instances.
     * 
     * @param subjectName the name of the subject
     * @param grade the grade received (A, B, C, etc.)
     * @param credits the number of credits
     * @param semester the semester number
     */
    public Subject(String subjectName, String grade, int credits, int semester) {
        this.subjectName = subjectName;
        this.grade = grade;
        this.credits = credits;
        this.semester = semester;
    }

    // Getters and Setters

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    @Override
    public String toString() {
        return String.format("Subject{name='%s', grade='%s', credits=%d, semester=%d}",
                subjectName, grade, credits, semester);
    }
}