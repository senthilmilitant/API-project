package com.omrbranch.pojo.manageuserfavourites;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManageUserFavourites_Output_Pojo {
	public int status;
	public String message;
	public ArrayList<DatumOfManageUserFavorites> data;
	public int cart_count;
	public String currency;

}
