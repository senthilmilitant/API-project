package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoint;
import com.omrbranch.globaldata.GlobalData;
import com.omrbranch.objectmanager.PayloadObjectManager;
import com.omrbranch.payload.AddressPayload;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.citylist.CityList_Input_Pojo;
import com.omrbranch.pojo.citylist.CityList_Output_Pojo;
import com.omrbranch.pojo.citylist.DatumOfCity;
import com.omrbranch.pojo.deleteaddress.DeleteUserAddress_Input_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteUserAddress_Output_Pojo;
import com.omrbranch.pojo.getuseraddress.GetUserAddress_Output_pojo;
import com.omrbranch.pojo.statelist.StateList;
import com.omrbranch.pojo.statelist.StateList_Output_Pojo;
import com.omrbranch.pojo.updateaddress.UpdateUserAddress_Input_Pojo;
import com.omrbranch.pojo.updateaddress.UpdateUserAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC002_AddressStep extends BaseClass {

	@Given("User adds headers for StateList")
	public void userAddsHeadersForStateList() {
		addHeader("accept", "application/json");
	}

	@When("User sends {string} request to StateList endpoint")
	public void userSendsRequestToStateListEndpoint(String request) {
		response = sendRequest(request, Endpoint.STATELIST);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the stateList response message matches {string} and save the state id")
	public void userShouldVerifyTheStateListResponseMessageMatchesAndSaveTheStateId(String expStateName) {
		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
		ArrayList<StateList> stateList = stateList_Output_Pojo.getData();
		for (StateList eachStateList : stateList) {
			String actStateName = eachStateList.getName();
			if (expStateName.equals(actStateName)) {
				Assert.assertEquals("Verify state Name", expStateName, actStateName);
				int stateIdNum = eachStateList.getId();
				String stateIdText = String.valueOf(stateIdNum);
				System.out.println("State id::" + stateIdText);
				GlobalData.getGlobalDataInstance().setStateId(stateIdNum);
				GlobalData.getGlobalDataInstance().setStateIdText(stateIdText);

				break;
			}

		}

	}

	@Given("User adds headers for CityList")
	public void userAddsHeadersForCityList() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User adds request body with state id for city list")
	public void userAddsRequestBodyWithStateIdForCityList() {
		String stateIdText = GlobalData.getGlobalDataInstance().getStateIdText();
		CityList_Input_Pojo cityList_Input_Pojo = PayloadObjectManager.getPayloadInstance().getAddressPayload()
				.addCityListPayload(stateIdText);

		// CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(stateIdText);
		addPayload(cityList_Input_Pojo);

	}

	@When("User sends {string} request to CityList endpoint")
	public void userSendsRequestToCityListEndpoint(String request) {
		response = sendRequest(request, Endpoint.CITYLIST);
		GlobalData.getGlobalDataInstance().setStatusCode(getStatusCode(response));

	}

	@Then("User should verify the cityList response message matches {string} and save the city id")
	public void userShouldVerifyTheCityListResponseMessageMatchesAndSaveTheCityId(String expCityName) {
		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);

		ArrayList<DatumOfCity> cityList = cityList_Output_Pojo.getData();
		for (DatumOfCity eachCityList : cityList) {
			String actCityName = eachCityList.getName();
			if (actCityName.equals(expCityName)) {
				int cityIdNum = eachCityList.getId();
				GlobalData.getGlobalDataInstance().setCityId(cityIdNum);
				break;
			}
		}

	}

	@Given("User adds headers and bearer authorization for accessing address endpoints")
	public void userAddsHeadersAndBearerAuthorizationForAccessingAddressEndpoints() {
		// 1. Header
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@When("User adds request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void userAddsRequestBodyForAddNewAddress(String first_name, String last_name, String mobile,
			String apartment, String state, String city, String country, String zipcode, String address,
			String address_type) {

		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = PayloadObjectManager.getPayloadInstance()
				.getAddressPayload().addAddressPayload(first_name, last_name, mobile, apartment, state, city, country,zipcode, address, address_type);
		// AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(first_name, last_name, mobile, apartment, state, city, country, zipcode, address, address_type);
		addPayload(addUserAddress_Input_Pojo);

	}

	@Then("User sends {string} request to addUserAddress endpoint")
	public void userSendsRequestToAddUserAddressEndpoint(String request) {
		response = sendRequest(request, Endpoint.ADDUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the addUserAddress response message matches {string} and save the address id")
	public void userShouldVerifyTheAddUserAddressResponseMessageMatchesAndSaveTheAddressId(
			String expAddAddressMessage) {
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		System.out.println(getResBodyAsPrettyString(response));
		String actMessage = addUserAddress_Output_Pojo.getMessage();
		System.out.println(actMessage);
		Assert.assertEquals("Verify addUserAddress Endpoint", expAddAddressMessage, actMessage);
		int addressId = addUserAddress_Output_Pojo.getAddress_id();
		GlobalData.getGlobalDataInstance().setAddressId(addressId);
		String addressIdText = String.valueOf(addressId);
		GlobalData.getGlobalDataInstance().setAddressIdText(addressIdText);
	}

	@When("User adds request body to update address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void userAddsRequestBodyToUpdateAddress(String address_id, String first_name, String last_name,
			String mobile, String apartment, String state, String city, String country, String zipcode, String address,
			String address_type) {
		String addressIdText = GlobalData.getGlobalDataInstance().getAddressIdText();
		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = PayloadObjectManager.getPayloadInstance()
				.getAddressPayload().updateUserAddressPayload(addressIdText,first_name, last_name, mobile, apartment, state, city, country, zipcode, address, address_type);
     	//UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(addressIdText,first_name, last_name, mobile, apartment, state, city, country, zipcode, address, address_type);
     	addPayload(updateUserAddress_Input_Pojo);

	}

	@When("User sends {string} request to updateUserAddress endpoint")
	public void userSendsRequestToUpdateUserAddressEndpoint(String request) {
		response = sendRequest(request, Endpoint.UPDATEUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the updateUserAddress response message matches {string}")
	public void userShouldVerifyTheUpdateUserAddressResponseMessageMatches(String expUpdateAddressMessage) {
		UpdateUserAddress_Output_Pojo updateUserAddress_Output_Pojo = response.as(UpdateUserAddress_Output_Pojo.class);
		System.out.println(getResBodyAsPrettyString(response));
		String actUpdateAddressMessage = updateUserAddress_Output_Pojo.getMessage();
		System.out.println(actUpdateAddressMessage);
		Assert.assertEquals("Verify update address message", actUpdateAddressMessage, expUpdateAddressMessage);

	}

	@Given("User adds headers and bearer authorization for accessing get address endpoints")
	public void userAddsHeadersAndBearerAuthorizationForAccessingGetAddressEndpoints() {
		List<Header> listHeader = new ArrayList<Header>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);

	}

	@When("User sends {string} request to GetUserAddress endpoint")
	public void userSendsRequestToGetUserAddressEndpoint(String req) {
		response = sendRequest(req, Endpoint.GETUSERADDRESS);
		System.out.println(getResBodyAsPrettyString(response));
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the GetUserAddress response message matches {string}")
	public void userShouldVerifyTheGetUserAddressResponseMessageMatches(String expMessage) {
		GetUserAddress_Output_pojo getUserAddress_Output_pojo = response.as(GetUserAddress_Output_pojo.class);
		String actMessage = getUserAddress_Output_pojo.getMessage();
		Assert.assertEquals("Verify get user message", actMessage, expMessage);

	}

	@When("User adds request body with address id")
	public void userAddsRequestBodyWithAddressId() {
		String addressIdText = GlobalData.getGlobalDataInstance().getAddressIdText();
		DeleteUserAddress_Input_Pojo deleteUserAddress_Input_Pojo = PayloadObjectManager.getPayloadInstance().getAddressPayload().deleteAddressPayload(addressIdText);
		//DeleteUserAddress_Input_Pojo deleteUserAddress_Input_Pojo = new DeleteUserAddress_Input_Pojo(addressIdText);
		addPayload(deleteUserAddress_Input_Pojo);

	}

	@When("User sends {string} request to DeleteAddress endpoint")
	public void userSendsRequestToDeleteAddressEndpoint(String req) {

		response = sendRequest(req, Endpoint.DELETEUSERADDRESS);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the DeleteAddress response message matches {string}")
	public void userShouldVerifyTheDeleteAddressResponseMessageMatches(String expMessage) {

		DeleteUserAddress_Output_Pojo deleteUserAddress_Output_Pojo = response.as(DeleteUserAddress_Output_Pojo.class);
		String actMessage = deleteUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify Delete message", expMessage, actMessage);

	}

}
