package com.omrbranch.pojo.getuserfavourites;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetUserFavourites_Out_Pojo {
	public int status;
	public String message;
	public ArrayList<DatumOfGetUserFavourites> data;
	public int cart_count;
	public String currency;
}
