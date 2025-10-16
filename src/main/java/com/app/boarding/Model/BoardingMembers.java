package com.app.boarding.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "boarding_members") 
public class BoardingMembers {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	@Column(name = "board_id")
	private Long boardingId;
	@Column(name = "emp_name")
	private String empName;
	private String domain;
	private String doj;
	private String address;
	private Long phone;
	@Column(name = "mail_id")
	private String mailId;
}
