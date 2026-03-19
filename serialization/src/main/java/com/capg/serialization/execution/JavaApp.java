package com.capg.serialization.execution;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.capg.serialization.entity.Project;
import com.capg.serialization.entity.Student;
import com.capg.serialization.filehandler.FileHandler;

public class JavaApp {
	public static void execution() {
		Project p1=new Project(1,"bms","event booking app");
		Project p2=new Project(2,"lms","learning app");
		Project p3=new Project(3,"gpay","upi payment app");
		
		List<Project> projects=new ArrayList<Project>();
		projects.add(p1);
		projects.add(p2);
		projects.add(p3);
		
		Student s1=new Student(1,"raja","raja@email",9876543210L,projects);
		Student s2=new Student(2,"rani","rani@email",9876543211L,projects);
		Student s3=new Student(3,"rocky","rocky@email",9876543212L,projects);
		
		List<Student> student=new ArrayList<Student>();
		student.add(s1);
		student.add(s2);
		student.add(s3);
		
		try {
			FileHandler.createTheFile();
			FileHandler.serialization(student);
			FileHandler.deserialization();
			FileHandler.deleteTheFile();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
}
