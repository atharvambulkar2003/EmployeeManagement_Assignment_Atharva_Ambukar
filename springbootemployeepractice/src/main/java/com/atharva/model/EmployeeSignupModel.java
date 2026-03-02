package com.atharva.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeSignupModel {
	private String username;
	private String password;
	private String name;
	private String role;
	private String city;
}
