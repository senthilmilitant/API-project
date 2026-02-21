package com.omrbranch.pojo.login;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRole {
	 public int id;
	    public String role;
	    public String name;
	    public String status;
	    public String created_at;
	    public String updated_at;
	    public Pivot pivot;
}
