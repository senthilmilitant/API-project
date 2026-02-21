package com.omrbranch.pojo.createorder;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AstateOfCreateOrder {
	public int id;
	public String name;
	public int country_id;
	public String status;
	public CountryOfCreateOrder country;
}
