package com.omrbranch.pojo.getsearchresult;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttributeOptionOfGetSearchResult {
	public int id;
	public int attribute_id;
	public String value;
	public String status;
	public String created_at;
	public String updated_at;
}
