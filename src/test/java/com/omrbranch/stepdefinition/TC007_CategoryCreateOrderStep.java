package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoint;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.addtocart.AddToCart_Input_Pojo;
import com.omrbranch.pojo.addtocart.AddToCart_Output_Pojo;
import com.omrbranch.pojo.createorder.CreateOder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;

public class TC007_CategoryCreateOrderStep extends BaseClass {


	@Given("User sets bearer authorization to AddToCart endpoint")
	public void userSetsBearerAuthorizationToAddToCartEndpoint() {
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

	@When("User sets request body and using saved variant ID")
	public void userSetsRequestBodyAndUsingSavedVariantID() {
		String searchProductIdText = GlobalData.getGlobalDataInstance().getProductIdText();
		String variationIdText = GlobalData.getGlobalDataInstance().getVariationIdText();
		String type = "plus";
		System.out.println(searchProductIdText);
		System.out.println(variationIdText);

		AddToCart_Input_Pojo addToCart_Input_Pojo = new AddToCart_Input_Pojo(searchProductIdText, variationIdText,
				type);
		addPayload(addToCart_Input_Pojo);
	}

	@When("User sends {string} request to  AddToCart endpoint")
	public void userSendsRequestToAddToCartEndpoint(String request) {
		response = sendRequest(request, Endpoint.ADDTOCART);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("Verify the response message is {string}")
	public void verifyTheResponseMessageIs(String expMessage) {
		AddToCart_Output_Pojo addToCart_Output_Pojo = response.as(AddToCart_Output_Pojo.class);
		String actMessage = addToCart_Output_Pojo.getMessage();
		Assert.assertEquals("Verify addto cart response message", actMessage, expMessage);
	}
	

	@Given("User sets bearer authorization for Create Order endpoint")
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
	@When("User sets request body to create order with {string}, {string}, {string}, {string}, {string}, {string}")
	public void userSetsRequestBodyToCreateOrderWith(String paymentMethod, String cardNumber, String cardType, String month, String year, String cvv) {
		CreateOder_Input_Pojo createOder_Input_Pojo = new CreateOder_Input_Pojo(paymentMethod, cardNumber, cardType,
				month, year, cvv);

		addPayload(createOder_Input_Pojo);
	   
	}
	@When("User sends {string} request to the Create Order endpoint")
	public void userSendsRequestToTheCreateOrderEndpoint(String request) {
		response = sendRequest(request, Endpoint.CREATEORDER);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	   
	}
	@Then("Verify the response message is {string} and save the order id")
	public void verifyTheResponseMessageIsAndSaveTheOrderId(String expMessage) {
		CreateOrder_Output_Pojo createOrder_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
		String actMessage = createOrder_Output_Pojo.getMessage();
		Assert.assertEquals("Verify creat order response message", actMessage, expMessage);
	   
	}




}
