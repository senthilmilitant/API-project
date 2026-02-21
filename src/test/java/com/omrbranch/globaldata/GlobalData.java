package com.omrbranch.globaldata;

import lombok.Data;

@Data
public class GlobalData {
	
	private static GlobalData globalDataInstance;
	
	private GlobalData() {
		
	}
    private String logToken;
	private int statusCode;
	private int stateId;
	private String stateIdText;
	private int cityId;
	private int addressId;
	private String addressIdText;
	private String subCategoryItText;
	private String variationIdText;
	private String productIdText;
	private String specifications;
	private String categoryIdText;
	private String type;
	private String searchProductIdText;
	private String cartIdText;
	private String category_idText;
	private String variation_iText;
	private String cart_IdText;
	private String address_idText;
	
	public synchronized static GlobalData getGlobalDataInstance() {
		if(globalDataInstance==null) {
			globalDataInstance = new GlobalData();
		}
		return globalDataInstance;
	}

}
