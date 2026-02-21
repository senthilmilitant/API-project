package com.omrbranch.pojo.citylist;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CityList_Output_Pojo {
	  public int status;
	    public String message;
	    public ArrayList<DatumOfCity> data;
}
