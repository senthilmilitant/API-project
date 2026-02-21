package com.omrbranch.pojo.getuseraddress;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetUserAddress_Output_pojo {
	public int status;
	public String message;
	public ArrayList<DatumOfUserAddress> data;
}
