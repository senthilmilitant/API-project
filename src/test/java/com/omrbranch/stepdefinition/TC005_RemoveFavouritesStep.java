package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoint;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.getuserfavourites.GetUserFavourites_Out_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Input_Pojo;
import com.omrbranch.pojo.manageuserfavourites.ManageUserFavourites_Output_Pojo;

import io.cucumber.java.en.*;
import io.restassured.http.Header;
import io.restassured.http.Headers;

public class TC005_RemoveFavouritesStep extends BaseClass {

	@Given("User sets bearer authorization for managing favourites")
	public void userSetsBearerAuthorizationForManagingFavourites() {
		initRequest();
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

	@Given("User sets request body with saved variant ID to remove from favourites")
	public void userSetsRequestBodyWithSavedVariantIDToRemoveFromFavourites() {
		String productItText = GlobalData.getGlobalDataInstance().getProductIdText();
		String variationIdText = GlobalData.getGlobalDataInstance().getVariationIdText();
		System.out.println(productItText);
		System.out.println(variationIdText);
		ManageUserFavourites_Input_Pojo manageUserFavourites_Input_Pojo = new ManageUserFavourites_Input_Pojo(
				productItText, variationIdText);
		addPayload(manageUserFavourites_Input_Pojo);

	}

	@When("User sends {string} request to the ManageFavourites endpoint remove")
	public void userSendsRequestToTheManageFavouritesEndpointRemove(String request) {
		response = sendRequest(request, Endpoint.MANAGEUSERFAVOURITES);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@When("User sends {string} request to the GetFavourites endpoint remove")
	public void userSendsRequestToTheGetFavouritesEndpointRemove(String request) {
		response = sendRequest(request, Endpoint.GETUSERFAVOURITES);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("Verify the response status code is {int}")
	public void verifyTheResponseStatusCodeIs(int expStatusCode) {
		int actStatusCode = GlobalData.getGlobalDataInstance().getStatusCode();
		Assert.assertEquals("Verify statuscode", expStatusCode, actStatusCode);
		System.out.println("Actual statusCode" + actStatusCode);
	}

	@Then("Verify the Remove product response message is {string}")
	public void verifyTheRemoveProductResponseMessageIs(String expMessage) {
		ManageUserFavourites_Output_Pojo manageUserFavourites_Output_Pojo = response
				.as(ManageUserFavourites_Output_Pojo.class);
		String actMessage = manageUserFavourites_Output_Pojo.getMessage();
		Assert.assertEquals("verify message", actMessage, expMessage);
	}

	@Given("User sets bearer authorization for retrieving favourites")
	public void userSetsBearerAuthorizationForRetrievingFavourites() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);
	}

	@Then("Verify the favourites list response message is {string}")
	public void verifyTheFavouritesListResponseMessageIs(String expMessage) {
		GetUserFavourites_Out_Pojo getUserFavourites_Out_Pojo = response.as(GetUserFavourites_Out_Pojo.class);
		String actMessage = getUserFavourites_Out_Pojo.getMessage();
		Assert.assertEquals("Verify message", actMessage, expMessage);

	}

}
