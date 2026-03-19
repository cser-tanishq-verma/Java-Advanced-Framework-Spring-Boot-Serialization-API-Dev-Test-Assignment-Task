package com.capg.serialization.filehandler;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.capg.serialization.entity.Project;
import com.capg.serialization.entity.Student;

import tools.jackson.databind.ObjectMapper;

public class FileHandler {
	private static final String PATH="src/main/resources/Student.json";
	private static final File FILE=new File(PATH);
	private static final ObjectMapper OBJECT_MAPPER =new ObjectMapper();
	public static void createTheFile() throws IOException {
		if(FILE.createNewFile()) {
			System.out.println("file created successfully");
		}
		else {
			System.out.println("file already exists");
		}
	}
	
	public static void serialization(List<Student> student) {
		OBJECT_MAPPER.writeValue(FILE, student);
		System.out.println("serialization done successfully");
	}
	
	public static void deserialization() {
		Student[] students=OBJECT_MAPPER.readValue(FILE, Student[].class);
		for (Student student : students) {
			System.out.println(student);
			List<Project>projects=student.getProjects();
			for (Project project : projects) {
				System.out.println(project);
			}
		}
	}
	
	public static void deleteTheFile() {
		if(FILE.delete()) {
			System.out.println("JSON file deleted");
		}
		else {
			System.out.println("JSON file dosent exists");
		}
	}
}
