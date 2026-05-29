package com.TaskManagementTool_b72.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UserProfileUpdateDTO {
	
	public String userEmail;
	public String userName;
	public String department;
	public String designation;
	public String organizationName;
	public boolean active;
	
	
	
	

}
