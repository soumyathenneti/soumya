package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.adduseraddress.pojo.AddUserAddress_Input_Pojo;
import com.omrbranch.adduseraddress.pojo.AddUserAddress_Output_Pojo;
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.deleteaddress.pojo.DeleteAddress_Input_Pojo;
import com.omrbranch.deleteaddress.pojo.DeleteAddress_Output_Pojo;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.citylist.CityList_Input_Pojo;
import com.omrbranch.pojo.citylist.CityList_Output_Pojo;
import com.omrbranch.pojo.citylist.Datum;
import com.omrbranch.pojo.login.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.statelist.pojo.StateList;
import com.omrbranch.statelist.pojo.StateList_Output_Pojo;
import com.omrbranch.updateaddress.UpdateAddress_Input_Pojo;
import com.omrbranch.updateaddress.UpdateAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_002_AddressStep extends BaseClass{
	Response response;
	String logtoken;
	String stateId;
	String addressId;
	RequestSpecification request;
	
	@Given("User adds headers for StateList")
	public void user_adds_headers_for_state_list() {
		initRestAssured();
		addHeader("accept", "application/json");
		String logtoken = GlobalDatas.getGlobalDataInstance().getLogtoken();
		addHeader("Authorization", "Bearer " + GlobalDatas.getGlobalDataInstance().getLogtoken());

	   
	}
	@When("User sends {string} request to StateList endpoint")
	public void user_sends_request_to_state_list_endpoint(String string) {
	 response = getRequest(string, Endpoints.STATELIST);
		printResponse(response);


	    }
	@Then("User should verify the stateList response message matches {string} and save the state id")
	public void user_should_verify_the_state_list_response_message_matches_and_save_the_state_id(String expectedMessage) {
		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
		 String actualMessage = stateList_Output_Pojo.getMessage(); // ok
		 
	        ArrayList<StateList> stateList = stateList_Output_Pojo.getData();
	        for (StateList eachStateList : stateList) {
	            String stateName = eachStateList.getName();
	            if (stateName.equals("Tamil Nadu")) {
	                int stateIdNum = eachStateList.getId();
	                String stateIdText = String.valueOf(stateIdNum);
	                
	                GlobalDatas.getGlobalDataInstance().setStateId(stateIdNum);
	                GlobalDatas.getGlobalDataInstance().setStateIdText(stateIdText);
	     		   Assert.assertEquals("Verify stateList response message", expectedMessage, stateName);

	                System.out.println("Tamil Nadu stateId: " + stateIdText);
	                break;
	            }
	        }
	}





	
	
	@Given("User adds headers for CityList")
	public void user_adds_headers_for_city_list() {
		initRestAssured();
		List<Header> listHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);

	    
	}
	@When("User adds request body with state id for city list")
	public void user_adds_request_body_with_state_id_for_city_list() {
		CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(
				GlobalDatas.getGlobalDataInstance().getStateIdText());
		System.out.println(GlobalDatas.getGlobalDataInstance().getStateIdText() + "state id");
		addPayload(cityList_Input_Pojo);

	    
	}
	@When("User sends {string} request to CityList endpoint")
	public void user_sends_request_to_city_list_endpoint(String requestType) {
		response = getRequest(requestType, Endpoints.CITYLIST);
		int statusCode = getStatusCode(response);
		GlobalDatas.getGlobalDataInstance().setStatusCode(statusCode);


		
	}
	@Then("User should verify the cityList response message matches {string} and save the city id")
	public void user_should_verify_the_city_list_response_message_matches_and_save_the_city_id(String expCityName) {
		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);

		ArrayList<Datum> cityList = cityList_Output_Pojo.getData();
		for (Datum eachCityList : cityList) {
			String cityName = eachCityList.getName();
			if (cityName.equals("Yercaud")) {
				int cityIdNum = eachCityList.getId();
				String cityIdText = String.valueOf(cityIdNum);

				GlobalDatas.getGlobalDataInstance().setCityId(cityIdNum);
				GlobalDatas.getGlobalDataInstance().setCityIdText(cityIdText);
				Assert.assertEquals("Verify the CityName", cityName, expCityName);

				break;
			}

		}

	}
	
	
	@Given("User adds headers and bearer authorization for accessing address endpoints")
	public void user_adds_headers_and_bearer_authorization_for_accessing_address_endpoints() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		String logtoken = GlobalDatas.getGlobalDataInstance().getLogtoken();
		Header h3 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDataInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	    
	}
	@When("User adds request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_adds_request_body_for_add_new_address(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
		int stateId = GlobalDatas.getGlobalDataInstance().getStateId();
		int cityId = GlobalDatas.getGlobalDataInstance().getCityId();

		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(
				"Soumya", "Thenneti", "9944152058", "AK", stateId, cityId, 101, "600095", "CHennai", "Home");
		addPayload(addUserAddress_Input_Pojo);

	}
	@Then("User sends {string} request to addUserAddress endpoint")
	public void user_sends_request_to_add_user_address_endpoint(String type) {
		response = getRequest(type, Endpoints.ADDADDRESS);
		
	    
	}
	@Then("User should verify the addUserAddress response message matches {string} and save the address id")
	public void user_should_verify_the_add_user_address_response_message_matches_and_save_the_address_id(String expMessage) {
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		
		int addressId = addUserAddress_Output_Pojo.getAddress_id();
		String actMessage = addUserAddress_Output_Pojo.getMessage();
		System.out.println(addressId);
		String address_Id = String.valueOf(addressId);

		GlobalDatas.getGlobalDataInstance().setAddressId(String.valueOf(addressId));
		Assert.assertEquals("verify the adduserAddress message", actMessage, expMessage);

		System.out.println("Address ID saved: " + addressId);

	}
	
	
	@When("User adds request body to update address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_adds_request_body_to_update_address(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
		int stateId = GlobalDatas.getGlobalDataInstance().getStateId();
		int cityId = GlobalDatas.getGlobalDataInstance().getCityId();
		String addressId = GlobalDatas.getGlobalDataInstance().getAddressId();

		UpdateAddress_Input_Pojo updateAddress_Input_Pojo = new UpdateAddress_Input_Pojo(addressId, "Soumya", "Thenneti",
				"9500423117", "AK", stateId, cityId, 101, "600095", "Chennai", "Home");
		addPayload(updateAddress_Input_Pojo);

	}
	@When("User sends {string} request to updateUserAddress endpoint")
	public void user_sends_request_to_update_user_address_endpoint(String type) {
		response = getRequest(type, Endpoints.UPDATEADDRESS);
		printResponse(response);

	    
	}
	@Then("User should verify the updateUserAddress response message matches {string}")
	public void user_should_verify_the_update_user_address_response_message_matches(String expectedMessage) {
		UpdateAddress_Output_Pojo updateAddress_Ouput_Pojo = response.as(UpdateAddress_Output_Pojo.class);

		String actualMessage = response.jsonPath().getString("message");
		 Assert.assertEquals("Verify updateUserAddress response message", expectedMessage, actualMessage);	
	}
	
	
	@Given("User adds headers and bearer authorization for accessing get address endpoints")
	public void user_adds_headers_and_bearer_authorization_for_accessing_get_address_endpoints() {
		initRestAssured();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		String logtoken = GlobalDatas.getGlobalDataInstance().getLogtoken();
		Header h3 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDataInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	    
	}
	@When("User sends {string} request to GetUserAddress endpoint")
	public void user_sends_request_to_get_user_address_endpoint(String method) {
		response = getRequest(method, "/getUserAddress");
	    printResponse(response);

	    
	}
	@Then("User should verify the GetUserAddress response message matches {string}")
	public void user_should_verify_the_get_user_address_response_message_matches(String expectedMessage) {
		String actualMessage = response.jsonPath().getString("message");
		  Assert.assertEquals("Verify getUserAddress response message", expectedMessage, actualMessage);
	

	}
	
	
	@When("User adds request body with address id")
	public void user_adds_request_body_with_address_id() {
		String addressId = GlobalDatas.getGlobalDataInstance().getAddressId();
		DeleteAddress_Input_Pojo deleteaddress = new DeleteAddress_Input_Pojo(addressId);

		addPayload(deleteaddress);

	}
	@When("User sends {string} request to DeleteAddress endpoint")
	public void user_sends_request_to_delete_address_endpoint(String type) {
		Response response = getRequest("DELETE", "/deleteAddress");
		printResponse(response);

	    
	}
	@Then("User should verify the DeleteAddress response message matches {string}")
	public void user_should_verify_the_delete_address_response_message_matches(String expectedMessage) {
		DeleteAddress_Output_Pojo deleteAddress_Output_Pojo = response
				.as(DeleteAddress_Output_Pojo.class);

		String actualMessage = response.jsonPath().getString("message");
	    Assert.assertEquals("Verify DeleteAddress response message", expectedMessage, actualMessage);

	    
	}



















}
