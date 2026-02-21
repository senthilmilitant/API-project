package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoint;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.addtocart.AddToCart_Input_Pojo;
import com.omrbranch.pojo.addtocart.AddToCart_Output_Pojo;
import com.omrbranch.pojo.clearcart.ClearCart_Output_Pojo;
import com.omrbranch.pojo.createorder.CreateOder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.getcartItems.DatumOfGetCartItems;
import com.omrbranch.pojo.getcartItems.GetCartItems_Output_Pojo;
import com.omrbranch.pojo.getsearchresult.DatumOfGetSearchResult;
import com.omrbranch.pojo.getsearchresult.GetSearchResult_Input_Pojo;
import com.omrbranch.pojo.getsearchresult.GetSearchResult_Output_Pojo;
import com.omrbranch.pojo.getsearchresult.VariationOfGetSearchResult;
import com.omrbranch.pojo.searchproduct.DatumOfSearchProduct;
import com.omrbranch.pojo.searchproduct.SearchProduct_Input_Pojo;
import com.omrbranch.pojo.searchproduct.SearchProduct_Output_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Output_Pojo;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;

public class TC006_CreateOrderBySearchStep extends BaseClass {

	@Given("User sets bearer authorization for ClearCart endpoint")
	public void userSetsBearerAuthorizationForClearCartEndpoint() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);

	}

	@When("User sends {string} request to the ClearCart endpoint")
	public void userSendsRequestToTheClearCartEndpoint(String request) {
		response = sendRequest(request, Endpoint.CLEARCART);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the ClearCart response message is {string}")
	public void verifyTheClearCartResponseMessageIs(String expMessage) {
		ClearCart_Output_Pojo clearCart_Output_Pojo = response.as(ClearCart_Output_Pojo.class);
		String actMessage = clearCart_Output_Pojo.getMessage();
		System.out.println("Clear cart response message : "+actMessage);
		Assert.assertEquals("Verify ClearCart response message", actMessage, expMessage);
	}

	@Given("User sets headers for SearchProduct")
	public void userSetsHeadersForSearchProduct() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Content-Type", "application/json");
		listHeader.add(h1);
		listHeader.add(h3);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);

	}

	@When("User sets request body to search for product {string}")
	public void userSetsRequestBodyToSearchForProduct(String product) {
		SearchProduct_Input_Pojo searchProduct_Input_Pojo = new SearchProduct_Input_Pojo(product);
		addPayload(searchProduct_Input_Pojo);

	}

	@When("User sends {string} request to the SearchProduct endpoint")
	public void userSendsRequestToTheSearchProductEndpoint(String request) {
		response = sendRequest(request, Endpoint.SEARCHPRODUCT);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the search result includes product name {string} and Save the category ID and product ID from response")
	public void verifyTheSearchResultIncludesProductNameAndSaveTheCategoryIDAndProductIDFromResponse(
			String expProductName) {
		SearchProduct_Output_Pojo searchProduct_Output_Pojo = response.as(SearchProduct_Output_Pojo.class);
		ArrayList<DatumOfSearchProduct> searchProductList = searchProduct_Output_Pojo.getData();
		for (DatumOfSearchProduct eachProduct : searchProductList) {
			String actProductName = eachProduct.getText();
			if (actProductName.equals(expProductName)) {
				int category_id = eachProduct.getCategory_id();
				String categoryIdText = String.valueOf(category_id);
				GlobalData.getGlobalDataInstance().setCategoryIdText(categoryIdText);

				int productId = eachProduct.getId();
				String productIdText = String.valueOf(productId);
				GlobalData.getGlobalDataInstance().setSearchProductIdText(productIdText);

				String type = eachProduct.getType();
				GlobalData.getGlobalDataInstance().setType(type);

				System.out.println("Category id: " + category_id);
				System.out.println("Product id: " + productId);
				System.out.println("Type: " + type);

			}

		}
	}

	@Given("User sets bearer authorization for GetSearchProductList endpoint")
	public void userSetsBearerAuthorizationForGetSearchProductListEndpoint() {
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

	@When("User sets request body with saved product ID")
	public void userSetsRequestBodyWithSavedProductID() {
		String categoryIdText = GlobalData.getGlobalDataInstance().getCategoryIdText();
		String productIdText = GlobalData.getGlobalDataInstance().getSearchProductIdText();
		String type = GlobalData.getGlobalDataInstance().getType();
		GetSearchResult_Input_Pojo getSearchResult_Input_Pojo = new GetSearchResult_Input_Pojo(categoryIdText,
				productIdText, type);
		addPayload(getSearchResult_Input_Pojo);
	}

	@When("User sends {string} request to the GetSearchProductList endpoint")
	public void userSendsRequestToTheGetSearchProductListEndpoint(String request) {
		response = sendRequest(request, Endpoint.GETSEARCHRESULT);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the response includes product with specification {string} and save the variant ID")
	public void verifyTheResponseIncludesProductWithSpecificationAndSaveTheVariantID(String expSpecifications) {
		GetSearchResult_Output_Pojo getSearchResult_Output_Pojo = response.as(GetSearchResult_Output_Pojo.class);
		ArrayList<DatumOfGetSearchResult> getSearchResultList = getSearchResult_Output_Pojo.getData();
		for (DatumOfGetSearchResult getsearchResult : getSearchResultList) {
			ArrayList<VariationOfGetSearchResult> variationList = getsearchResult.getVariations();
			for (VariationOfGetSearchResult eachVariation : variationList) {
				String actSpecifications = eachVariation.getSpecifications();
				if (actSpecifications.equals(expSpecifications)) {
					int variationId = eachVariation.getId();
					String variationIdText = String.valueOf(variationId);
					GlobalData.getGlobalDataInstance().setVariationIdText(variationIdText);

					System.out.println("Variation Id: " + variationId);
				}

			}

		}

	}

	@Given("User sets bearer authorization for AddToCart endpoint")
	public void userSetsBearerAuthorizationForAddToCartEndpoint() {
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

	@When("User sets request body using saved variant ID")
	public void userSetsRequestBodyUsingSavedVariantID() {
		String searchProductIdText = GlobalData.getGlobalDataInstance().getSearchProductIdText();
		String variationIdText = GlobalData.getGlobalDataInstance().getVariationIdText();
		String type = "plus";

		AddToCart_Input_Pojo addToCart_Input_Pojo = new AddToCart_Input_Pojo(searchProductIdText, variationIdText,
				type);
		addPayload(addToCart_Input_Pojo);
	}

	@When("User sends {string} request to the AddToCart endpoint")
	public void userSendsRequestToTheAddToCartEndpoint(String request) {
		response = sendRequest(request, Endpoint.ADDTOCART);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the AddToCart response message is {string}")
	public void verifyTheAddToCartResponseMessageIs(String expMessage) {
		AddToCart_Output_Pojo addToCart_Output_Pojo = response.as(AddToCart_Output_Pojo.class);
		String actMessage = addToCart_Output_Pojo.getMessage();
		Assert.assertEquals("Verify addto cart response message", actMessage, expMessage);
	}

	@Given("User sets bearer authorization for GetCart endpoint")
	public void userSetsBearerAuthorizationForGetCartEndpoint() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);
	}

	@When("User sends {string} request to the GetCart endpoint")
	public void userSendsRequestToTheGetCartEndpoint(String request) {
		response = sendRequest(request, Endpoint.GETCARTITEMS);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the GetCart response message is {string} Save the cart ID")
	public void verifyTheGetCartResponseMessageIsSaveTheCartID(String expMessage) {
		GetCartItems_Output_Pojo getCartItems_Output_Pojo = response.as(GetCartItems_Output_Pojo.class);
		String actMessage = getCartItems_Output_Pojo.getMessage();
		Assert.assertEquals("verify get cart message", actMessage, expMessage);
		ArrayList<DatumOfGetCartItems> getCartItemList = getCartItems_Output_Pojo.getData();
		for (DatumOfGetCartItems eachCartItems : getCartItemList) {
			int cart_id = eachCartItems.getCart_id();
			String cartIdText = String.valueOf(cart_id);
			GlobalData.getGlobalDataInstance().setCartIdText(cartIdText);

			System.out.println("Cart id is : " + cart_id);
		}
	}

	@Given("User sets bearer authorization for SetAddress endpoint")
	public void userSetsBearerAuthorizationForSetAddressEndpoint() {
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

	@When("User sets request body with saved address ID and cart ID")
	public void userSetsRequestBodyWithSavedAddressIDAndCartID() {
		String addressIdText = GlobalData.getGlobalDataInstance().getAddressIdText();
		String cartIdText = GlobalData.getGlobalDataInstance().getCartIdText();
		SetAddress_Input_Pojo setAddress_Input_Pojo = new SetAddress_Input_Pojo(addressIdText, cartIdText);
		addPayload(setAddress_Input_Pojo);
	}

	@When("User sends {string} request to the SetAddress endpoint")
	public void userSendsRequestToTheSetAddressEndpoint(String request) {
		response = sendRequest(request, Endpoint.SETADDRESS);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the SetAddress response message is {string}")
	public void verifyTheSetAddressResponseMessageIs(String expMessage) {
		SetAddress_Output_Pojo setAddress_Output_Pojo = response.as(SetAddress_Output_Pojo.class);
		String actMessage = setAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify addto cart response message", actMessage, expMessage);
	}

	@Given("User sets bearer authorization for CreateOrder endpoint")
	public void userSetsBearerAuthorizationForCreateOrderEndpoint() {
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

	@When("User sets request body to create order with payment details")
	public void userSetsRequestBodyToCreateOrderWithPaymentDetails(DataTable dataTable) {

		List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> row : rows) {
			String paymentMethod = row.get("payment_method");
			String cardNumber = row.get("card_no");
			String cardType = row.get("card_type");
			String month = row.get("month");
			String year = row.get("year");
			String cvv = row.get("cvv");

			CreateOder_Input_Pojo createOder_Input_Pojo = new CreateOder_Input_Pojo(paymentMethod, cardNumber, cardType,
					month, year, cvv);

			addPayload(createOder_Input_Pojo);

		}
		
	}

	@When("User sends {string} request to the CreateOrder endpoint")
	public void userSendsRequestToTheCreateOrderEndpoint(String request) {
		response = sendRequest(request, Endpoint.CREATEORDER);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the CreateOrder response message is {string}")
	public void verifyTheCreateOrderResponseMessageIs(String expMessage) {
		CreateOrder_Output_Pojo createOrder_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
		String actMessage = createOrder_Output_Pojo.getMessage();
		Assert.assertEquals("Verify creat order response message", actMessage, expMessage);
	}
	@Given("User sets bearer authorization for ClearCart endpoint after the order")
	public void userSetsBearerAuthorizationForClearCartEndpointAfterTheOrder() {
 
		List<Header> lstHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
 
	}
 
	@When("User sends {string} request to the ClearCart endpoint after the order")
	public void userSendsRequestToTheClearCartEndpointAfterTheOrder(String reqType) {
 
		response = sendRequest(reqType, Endpoint.CLEARCART);
		GlobalData.getGlobalDataInstance().setStatusCode(getStatusCode(response));
 
	}
 
	@Then("Verify the ClearCart response message is {string} after the order")
	public void verifyTheClearCartResponseMessageIsAfterTheOrder(String expClearCartMessage) {
 
		ClearCart_Output_Pojo clearCart_Output_Pojo = response
				.as(ClearCart_Output_Pojo.class);
		String actClearCartMessage = clearCart_Output_Pojo.getMessage();
		System.out.println("Clear Cart Message = " + actClearCartMessage);
		Assert.assertEquals("Verify the Clear Cart Message", expClearCartMessage, actClearCartMessage);
 
	}
 

}
