package com.capg.serialization.entity;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Student implements Serializable{
	private Integer id;
	private String name;
	private String mail;
	private Long number;
	private List<Project> projects;
}
