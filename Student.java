package com.hibernate.practice;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Student {

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column
	private int studId;
	@Column
	private String studName;
	@Column
	private String studCity;
	@Column
	private int studAge;
	@Column
	private String studCourse;
}
