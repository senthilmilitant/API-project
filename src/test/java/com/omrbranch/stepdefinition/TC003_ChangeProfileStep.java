package com.omrbranch.stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoint;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.changeprofilepic.ChangeProfilePic_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;

public class TC003_ChangeProfileStep extends BaseClass {

	@Given("User sets bearer authorization using the saved logtoken for profile picture endpoint")
	public void userSetsBearerAuthorizationUsingTheSavedLogtokenForProfilePictureEndpoint() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		Header h3 = new Header("Content-Type", "multipart/form-data");
		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);

	}

	@Given("User sets multipart request body with valid image file for profile update")
	public void userSetsMultipartRequestBodyWithValidImageFileForProfileUpdate() {
		File file = new File("src/test/resources/images/SHEWAG.jpeg");
		addFormData("profile_picture", file);
	}

	@When("User sends {string} request to the ChangeProfile endpoint")
	public void userSendsRequestToTheChangeProfileEndpoint(String request) {
		response = sendRequest(request, Endpoint.CHANGEPROFILEPIC);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the response message is {string}")
	public void userShouldVerifyTheResponseMessageIs(String expMessage) {
		ChangeProfilePic_Output_Pojo changeProfilePic_Output_Pojo = response.as(ChangeProfilePic_Output_Pojo.class);
		String actMessage = changeProfilePic_Output_Pojo.getMessage();
		Assert.assertEquals("Verify change profile pic", actMessage, expMessage);
	}

}
