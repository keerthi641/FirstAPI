package com.app.functional;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GenerateOauthToken extends TestBase {
	
	public String getOAuthTokenEndpoint() {
		
		
		String res = "";
		Response response = RestAssured.given(reqspec.build())
		.baseUri("")
		.formParam("clientid", "")
		.formParam("clientsecret", "")
		.formParam("grantType", " ")
		.formParam("scope", "")
		.contentType(ContentType.URLENC).accept(ContentType.JSON).post();
		return res = response.jsonPath().getString("access_token");

	}

}
