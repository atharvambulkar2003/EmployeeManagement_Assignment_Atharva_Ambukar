package com.atharva.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeUpdateModel {
	private String username;
	private String password;
	private String name;
	private String role;
	private String city;
}
