package com.app.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
	@Table(name = "javastudent")
	
//@Cache(usage=CacheConcurrencyStrategy.READ_ONLY, region="productCache")
	public class Student {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int rollno;
		private String name;
		@Column(name = "studentmarks")
		private float marks;
		
		
		@Transient
		private String cityname;
		
		public int getRollno() {
			return rollno;
		}
		public void setRollno(int rollno) {
			this.rollno = rollno;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public float getMarks() {
			return marks;
		}
		public void setMarks(float marks) {
			this.marks = marks;
		}
		
		public String getCityname() {
			return cityname;
		}

		public void setCityname(String cityname) {
			this.cityname = cityname;
		}
//		@Override
//		public String toString() {

//			return "Student [rollno=" + rollno + ", name=" + name + ", marks=" + marks + ", cityname=" + cityname + "]";
		}	
