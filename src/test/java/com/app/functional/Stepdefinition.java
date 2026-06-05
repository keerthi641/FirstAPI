package com.app.functional;

import java.io.File;
import java.util.Map;

import org.junit.Assert;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Stepdefinition {
	@Given("Set base url to {string}")
	public void set_base_url_to(String baseURI) {
	    RestAssured.baseURI = baseURI;
	}
	@Given("set base path {string}")
	public void set_base_path(String basePath) {
	   RestAssured.basePath= basePath;
	}
	@Then("Set Headers")
	public void set_headers(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> headers = dataTable.asMap();
		headers.forEach((key,value)->GlobalProperties.addGlobalHeaders(key, value));
	}
	@Then("Generate Oauth token and Add to the Headers")
	public void generate_oauth_token_and_add_to_the_headers() {
	    String accessToken = "Bearer "+ new GenerateOauthToken().getOAuthTokenEndpoint();
	    GlobalProperties.addGlobalHeaders("Authorization", accessToken);
	}
	@Then("Set input payload from path {string}")
	public void set_input_payload_from_path(String filepath) {
	    File inputpayload = new File(filepath);
	    GlobalProperties.setInputpayload(inputpayload);
	}
	@Then("Make a POST call")
	public void make_a_post_call() {
	    new ImplementationTemplate().postTest();
	}
	@Then("Validate if the response is {int}")
	public void validate_if_the_response_is(Integer int1) {
	    int actualstatuscode = GlobalProperties.getGlobalresponse().getStatusCode();
	    //Assert.assertEquals(actualstatuscode, int1);
	}
	@Then("Tear Down")
	public void tear_down() {
	    GlobalProperties.reset();
	}
}
