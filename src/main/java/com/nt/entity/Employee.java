package com.nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Table(name = "emp")
@Data
public class Employee {
	@Id
	private String id;
	private String name;
	private Double salaray;
	private String addr;
	private String desg;
	private String phNo;
	private String isActive;
}
