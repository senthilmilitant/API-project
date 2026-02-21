package com.omrbranch.pojo.changeprofilepic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChangeProfilePic_Output_Pojo {
	public int status;
	public String message;
	public DataOfChangeProfilePic data;
	public int cart_count;

}
