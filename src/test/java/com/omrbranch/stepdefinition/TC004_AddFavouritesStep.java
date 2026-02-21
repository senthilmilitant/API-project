package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoint;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.categorylist.CategoryList_Output_Pojo;
import com.omrbranch.pojo.categorylist.DatumOfCategoryList;
import com.omrbranch.pojo.categorylist.DatumOfChildCatList;
import com.omrbranch.pojo.getuserfavourites.GetUserFavourites_Out_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Input_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Output_Pojo;
import com.omrbranch.pojo.productlist.DatumOfProductList;
import com.omrbranch.pojo.productlist.ProductList_Input_Pojo;
import com.omrbranch.pojo.productlist.ProductList_Output_Pojo;
import com.omrbranch.pojo.productlist.VariationList;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;

public class TC004_AddFavouritesStep extends BaseClass {

	@Given("User sets headers for category list")
	public void userSetsHeadersForCategoryList() {
		addHeader("accept", "application/json");
	}

	@When("User sends {string} request to the CategoryList endpoint")
	public void userSendsRequestToTheCategoryListEndpoint(String request) {
		response = sendRequest(request, Endpoint.CATEGORYLIST);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the category response message is {string}")
	public void userShouldVerifyTheCategoryResponseMessageIs(String expMessage) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String actMessage = categoryList_Output_Pojo.getMessage();
		Assert.assertEquals("Verify categorylist messge", actMessage, expMessage);

	}

	@Then("User saves the category ID for main category {string} and subcategory {string}")
	public void userSavesTheCategoryIDForMainCategoryAndSubcategory(String expCategoryName, String expSubCategoryName) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		ArrayList<DatumOfCategoryList> categoryList = categoryList_Output_Pojo.getData();
		for (DatumOfCategoryList eachCategory : categoryList) {
			String actCategoryName = eachCategory.getName();
			if (actCategoryName.equals(expCategoryName)) {
				int mainCategoryId = eachCategory.getId();
				System.out.println("main category Id: " + mainCategoryId);

				ArrayList<DatumOfChildCatList> subCategoryList = eachCategory.getChild_cat_list();
				for (DatumOfChildCatList eachSubCategory : subCategoryList) {
					String actSubCategoryName = eachSubCategory.getName();
					if (actSubCategoryName.equals(expSubCategoryName)) {
						int subCategoryId = eachSubCategory.getId();
						System.out.println("SubCatogory ID: " + subCategoryId);
						String subCategoryItText = String.valueOf(subCategoryId);
						GlobalData.getGlobalDataInstance().setSubCategoryItText(subCategoryItText);
					}

				}
			}
		}

	}

	@Given("User sets headers for product list")
	public void userSetsHeadersForProductList() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);
	}

	@Given("User sets request body with saved category ID and page number {string}")
	public void userSetsRequestBodyWithSavedCategoryIDAndPageNumber(String pageNumber) {
		String subCategoryItText = GlobalData.getGlobalDataInstance().getSubCategoryItText();
		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(subCategoryItText, pageNumber);
		addPayload(productList_Input_Pojo);
	}

	@When("User sends {string} request to the ProductList endpoint")
	public void userSendsRequestToTheProductListEndpoint(String request) {
		response = sendRequest(request, Endpoint.PRODUCTLIST);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the product response message is {string}")
	public void userShouldVerifyTheProductResponseMessageIs(String expMessage) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		String actMessage = productList_Output_Pojo.getMessage();
		Assert.assertEquals("Verify product list response message", actMessage, expMessage);
	}

	@Then("User saves the variant ID of product {string}")
	public void userSavesTheVariantIDOfProduct(String expProductName) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		ArrayList<DatumOfProductList> productList = productList_Output_Pojo.getData();
		for (DatumOfProductList eachProduct : productList) {
			String actProductName = eachProduct.getName();
			if (actProductName.equals(expProductName)) {
				int productId = eachProduct.getId();
				System.out.println("Product id: " + productId);
				String productItText = String.valueOf(productId);
				GlobalData.getGlobalDataInstance().setProductIdText(productItText);

				ArrayList<VariationList> variationList = eachProduct.getVariations();
				for (VariationList eachVariation : variationList) {
					String specifications = eachVariation.getSpecifications();

					System.out.println("Specification : " + specifications);
					if (specifications.equals("500 g")) {
						GlobalData.getGlobalDataInstance().setSpecifications(specifications);
						int variationId = eachVariation.getId();
						System.out.println("Variation id : " + variationId);
						String variationIdText = String.valueOf(variationId);
						GlobalData.getGlobalDataInstance().setVariationIdText(variationIdText);

					}

				}
			}
		}
	}

	@Then("User should verify the specification is {string}")
	public void userShouldVerifyTheSpecificationIs(String expSpecification) {
		String actSpecification = GlobalData.getGlobalDataInstance().getSpecifications();
		System.out.println("Actual specification is: " + actSpecification);
		Assert.assertEquals("Verify specification", actSpecification, expSpecification);
	}

	@Given("User sets bearer authorization using the saved logtoken for favourites")
	public void userSetsBearerAuthorizationUsingTheSavedLogtokenForFavourites() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		Header h3 = new Header("Content-Type", "application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);
	}

	@Given("User sets request body with saved variant ID to add to favourites")
	public void userSetsRequestBodyWithSavedVariantIDToAddToFavourites() {
		String productItText = GlobalData.getGlobalDataInstance().getProductIdText();
		String variationIdText = GlobalData.getGlobalDataInstance().getVariationIdText();
		System.out.println(productItText);
		System.out.println(variationIdText);
		ManageUserFavourites_Input_Pojo manageUserFavourites_Input_Pojo = new ManageUserFavourites_Input_Pojo(
				productItText, variationIdText);
		addPayload(manageUserFavourites_Input_Pojo);
	}

	@When("User sends {string} request to the ManageFavourites endpoint")
	public void userSendsRequestToTheManageFavouritesEndpoint(String request) {
		response = sendRequest(request, Endpoint.MANAGEUSERFAVOURITES);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the favourites response message is  {string}")
	public void userShouldVerifyTheFavouritesResponseMessageIs(String expMessage) {
		ManageUserFavourites_Output_Pojo manageUserFavourites_Output_Pojo = response
				.as(ManageUserFavourites_Output_Pojo.class);
		String actMessage = manageUserFavourites_Output_Pojo.getMessage();
		Assert.assertEquals("verify message", actMessage, expMessage);
	}

	@When("User sends {string} request to the GetFavourites endpoint")
	public void userSendsRequestToTheGetFavouritesEndpoint(String request) {
		response = sendRequest(request, Endpoint.GETUSERFAVOURITES);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the favourites list response message is {string}")
	public void userShouldVerifyTheFavouritesListResponseMessageIs(String expMessage) {
		// GetUserAddress_Output_pojo getUserAddress_Output_pojo =
		// response.as(GetUserAddress_Output_pojo.class);
		// String actMessage = getUserAddress_Output_pojo.getMessage();
		GetUserFavourites_Out_Pojo getUserFavourites_Out_Pojo = response.as(GetUserFavourites_Out_Pojo.class);
		String actMessage = getUserFavourites_Out_Pojo.getMessage();
		Assert.assertEquals("Verify message", actMessage, expMessage);
	}

}
