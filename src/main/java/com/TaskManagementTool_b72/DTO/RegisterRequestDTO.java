package com.TaskManagementTool_b72.DTO;

import com.TaskManagementTool_b72.Enum.Role;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RegisterRequestDTO {
	
	public String userName;
	public String userOfficialEmail;
	public String password;
	public Role role;

}
