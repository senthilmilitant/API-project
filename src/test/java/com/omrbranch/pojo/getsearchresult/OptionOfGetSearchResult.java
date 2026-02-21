package com.omrbranch.pojo.getsearchresult;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OptionOfGetSearchResult {
	public int id;
	public int product_id;
	public int variation_id;
	public String attribute_id;
	public int attribute_value_id;
	public String status;
	public String created_at;
	public String updated_at;
	public AttributeOptionOfGetSearchResult attribute_option;
}
