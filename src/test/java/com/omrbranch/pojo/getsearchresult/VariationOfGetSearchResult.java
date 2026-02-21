package com.omrbranch.pojo.getsearchresult;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VariationOfGetSearchResult {
	public int id;
	public int product_id;
	public String weight;
	public int unit_id;
	public int qty;
	public String price;
	public String special_price;
	public int max_qty;
	public String status;
	public String created_at;
	public String updated_at;
	public int cart_count;
	public String original_special_price;
	public int discount;
	public int is_available;
	public int is_favorite;
	public String specifications;
	public ArrayList<VariationOptionOfGetSearchResult> variation_option;
	public ArrayList<OptionOfGetSearchResult> options;
}
