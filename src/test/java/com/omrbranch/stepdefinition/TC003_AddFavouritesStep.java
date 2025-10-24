package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.pojo.categorylist.CategoryList;
import com.omrbranch.pojo.categorylist.CategoryList_Output_Pojo;
import com.omrbranch.pojo.categorylist.ChildCatList;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import junit.framework.Assert;

public class TC003_AddFavouritesStep extends BaseClass{
	Response response;
	String categoryId;
	@Given("User sets headers for category list")
	public void user_sets_headers_for_category_list() {
		initRestAssured();
		addHeader("accept", "application/json");
	    
	}
	@When("User sends {string} request to the CategoryList endpoint")
	public void user_sends_request_to_the_category_list_endpoint(String string) {
		 response = getRequest(string, Endpoints.CATEGORYLIST);
			printResponse(response);
	    
	}
	@Then("User should verify the category response message is {string}")
	public void user_should_verify_the_category_response_message_is(String expectedmessage) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		ArrayList<CategoryList> data = categoryList_Output_Pojo.getData();
		for (CategoryList categoryList : data) {
			String name = categoryList.getName();
			if (name.equals("Grocery")) {
				ArrayList<ChildCatList> child_cat_list = categoryList.getChild_cat_list();
				for (ChildCatList childCatList : child_cat_list) {
					String childCatName = childCatList.getName();
					if (childCatName.equals("Fruit & Nuts")) {
						int categoryId = childCatList.getId();
						String categoryListText = String.valueOf(categoryId);
						Assert.assertEquals("user verifying the response message",expectedmessage,childCatName);
						System.out.println(categoryId);
						break;
					}
				}
			}

		}

		
	    
	}
	@Then("User saves the category ID for main category {string} and subcategory {string}")
	public void user_saves_the_category_id_for_main_category_and_subcategory(String string, String string2) {
		
		String categoryListText = String.valueOf(categoryId);
		System.out.println(categoryId);
	    
	}
	
	@Given("User sets headers for product list")
	public void user_sets_headers_for_product_list() {
		initRestAssured();
		List<Header> listHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers = new Headers(listHeader);
		addHeaders(headers);
	}
	@Given("User sets request body with saved category ID and page number {string}")
	public void user_sets_request_body_with_saved_category_id_and_page_number(String string) {
	    
	}
	@When("User sends {string} request to the ProductList endpoint")
	public void user_sends_request_to_the_product_list_endpoint(String string) {
	    
	}
	@Then("User should verify the product response message is {string}")
	public void user_should_verify_the_product_response_message_is(String string) {
	    
	}
	@Then("User saves the variant ID of product {string}")
	public void user_saves_the_variant_id_of_product(String string) {
	    
	}
	@Then("User should verify the specification is {string}")
	public void user_should_verify_the_specification_is(String string) {
	    
	}
	
	@Given("User sets bearer authorization using the saved logtoken for favourites")
	public void user_sets_bearer_authorization_using_the_saved_logtoken_for_favourites() {
	    }
	@Given("User sets request body with saved variant ID to add to favourites")
	public void user_sets_request_body_with_saved_variant_id_to_add_to_favourites() {
	   
	}
	@When("User sends {string} request to the ManageFavourites endpoint")
	public void user_sends_request_to_the_manage_favourites_endpoint(String string) {
	     
	}
	@Then("User should verify the favourites response message is  {string}")
	public void user_should_verify_the_favourites_response_message_is(String string) {
	    
	}
	
	@When("User sends {string} request to the GetFavourites endpoint")
	public void user_sends_request_to_the_get_favourites_endpoint(String string) {
	    
	}
	@Then("User should verify the favourites list response message is {string}")
	public void user_should_verify_the_favourites_list_response_message_is(String string) {
	    
	}













}
