package com.omrbranch.pojo.getuserfavourites;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OptionOfGetUserFavourites {
	public int id;
	public int product_id;
	public int variation_id;
	public String attribute_id;
	public int attribute_value_id;
	public String status;
	public String created_at;
	public String updated_at;
	public AttributeOptionOfGetUserFavourites attribute_option;
}
