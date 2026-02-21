package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoint;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;

import io.cucumber.java.en.*;

public class TC001_LoginStep extends BaseClass {

	@Given("User adds required login headers")
	public void userAddsRequiredLoginHeaders() {
		addHeader("accept", "application/json");

	}

	@When("User adds basic authentication for login")
	public void userAddsBasicAuthenticationForLogin() {
		addBasicAuth(getUserName(), getPassword());

	}

	@When("User sends {string} request to the login endpoint")
	public void userSendsRequestToTheLoginEndpoint(String request) {
		response = sendRequest(request, Endpoint.POSTMANBASICAUTHLOGIN);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the login response body contains firstName {string} and save the logtoken")
	public void userShouldVerifyTheLoginResponseBodyContainsFirstNameAndSaveTheLogtoken(String expFirstName) {
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
				.as(PostmanBasicAuthLogin_Output_Pojo.class);

		String actFirstName = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		Assert.assertEquals("Verify First Name", expFirstName, actFirstName);
		String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		GlobalData.getGlobalDataInstance().setLogToken(logtoken);
	}

}
