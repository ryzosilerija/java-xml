package com.webservices.service;

import java.io.File;
import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.XMLConstants;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.xml.sax.SAXException;

import com.webservices.model.Student;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

/**
 * Service class responsible for XML transformation operations.
 * Provides methods to convert between POJO and XML representations.
 * Follows Single Responsibility Principle (SRP) - only handles transformations.
 * 
 * @author PI24SN
 * @version 1.0
 */
public class XmlTransformer {

    private final JAXBContext jaxbContext;

    /**
     * Constructor initializes JAXB context for Student class.
     * 
     * @throws JAXBException if context creation fails
     */
    public XmlTransformer() throws JAXBException {
        this.jaxbContext = JAXBContext.newInstance(Student.class);
    }

    /**
     * Transforms a Student POJO to XML string.
     * 
     * @param student the student object to transform
     * @return XML string representation
     * @throws JAXBException if marshaling fails
     */
    public String transformToXML(Student student) throws JAXBException {
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

        StringWriter writer = new StringWriter();
        marshaller.marshal(student, writer);
        return writer.toString();
    }

    /**
     * Transforms a Student POJO to XML file.
     * 
     * @param student the student object to transform
     * @param outputFile the output XML file
     * @throws JAXBException if marshaling fails
     */
    public void transformToXML(Student student, File outputFile) throws JAXBException {
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");
        marshaller.marshal(student, outputFile);
    }

    /**
     * Transforms XML string to Student POJO.
     * 
     * @param xmlContent the XML content as string
     * @return Student object
     * @throws JAXBException if unmarshaling fails
     */
    public Student transformToPOJO(String xmlContent) throws JAXBException {
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        StringReader reader = new StringReader(xmlContent);
        return (Student) unmarshaller.unmarshal(reader);
    }

    /**
     * Transforms XML file to Student POJO with XSD validation.
     * 
     * @param xmlFile the input XML file
     * @param xsdFile the XSD schema file for validation
     * @return Student object
     * @throws JAXBException if unmarshaling fails
     * @throws SAXException if schema validation fails
     */
    public Student transformToPOJO(File xmlFile, File xsdFile) throws JAXBException, SAXException {
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        
        // Set XSD schema for validation
        SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Schema schema = schemaFactory.newSchema(xsdFile);
        unmarshaller.setSchema(schema);
        
        return (Student) unmarshaller.unmarshal(xmlFile);
    }

    /**
     * Transforms XML file to Student POJO without validation.
     * 
     * @param xmlFile the input XML file
     * @return Student object
     * @throws JAXBException if unmarshaling fails
     */
    public Student transformToPOJO(File xmlFile) throws JAXBException {
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        return (Student) unmarshaller.unmarshal(xmlFile);
    }
}