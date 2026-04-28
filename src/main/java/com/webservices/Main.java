package com.webservices;

import com.webservices.model.Student;
import com.webservices.model.Subject;
import com.webservices.service.XmlTransformer;
import jakarta.xml.bind.JAXBException;

import java.io.File;

/**
 * Main application demonstrating JAXB marshaling and unmarshaling.
 * 
 * @author PI24SN
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        try {
            // Create sample student with subjects
            Student student = createSampleStudent();

            // Initialize transformer
            XmlTransformer transformer = new XmlTransformer();

            // Transform to XML and print
            System.out.println("=== Marshaling: Student to XML ===");
            String xmlOutput = transformer.transformToXML(student);
            System.out.println(xmlOutput);

            // Save to file
            File outputFile = new File("src/main/resources/generated-student.xml");
            transformer.transformToXML(student, outputFile);
            System.out.println("\nXML saved to: " + outputFile.getAbsolutePath());

            // Transform back to POJO
            System.out.println("\n=== Unmarshaling: XML to Student ===");
            Student unmarshaled = transformer.transformToPOJO(xmlOutput);
            System.out.println(unmarshaled);
            System.out.println("\nSubjects:");
            unmarshaled.getSubjects().forEach(System.out::println);

        } catch (JAXBException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static Student createSampleStudent() {
        Student student = new Student(
                "S12345",
                "John Doe",
                "john.doe@university.edu",
                21,
                3.85f,
                true
        );

        // Add 10+ subjects
        student.addSubject(new Subject("Introduction to Programming", "A", 4, 1));
        student.addSubject(new Subject("Data Structures", "A-", 4, 2));
        student.addSubject(new Subject("Web Development", "B+", 3, 2));
        student.addSubject(new Subject("Database Systems", "A", 4, 3));
        student.addSubject(new Subject("Computer Networks", "B", 3, 3));
        student.addSubject(new Subject("Operating Systems", "A-", 4, 4));
        student.addSubject(new Subject("Software Engineering", "A", 3, 4));
        student.addSubject(new Subject("Artificial Intelligence", "B+", 4, 5));
        student.addSubject(new Subject("Mobile Development", "A", 3, 5));
        student.addSubject(new Subject("Cloud Computing", "A-", 3, 6));
        student.addSubject(new Subject("Cybersecurity", "B+", 3, 6));

        return student;
    }
}