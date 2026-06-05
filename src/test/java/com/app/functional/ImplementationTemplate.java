package com.app.functional;

import java.util.ArrayList;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ImplementationTemplate extends TestBase {

	public Response getTest() {
		RequestSpecification request = setHeaders();
		request.log().all();
		Response response = null;
		response = request.get(RestAssured.baseURI + RestAssured.basePath);
		GlobalProperties.setGlobalresponse(response);
		return response;
	}

	public Response postTest() {
		RequestSpecification request = setHeaders();
		request.body(GlobalProperties.getInputpayload());
		request.log().all();
		Response response = null;
		response = request.post(RestAssured.baseURI + RestAssured.basePath);
		response.prettyPrint();
		GlobalProperties.setGlobalresponse(response);
		return response;
	}

	public Response putTest() {
		RequestSpecification request = setHeaders();
		request.body(GlobalProperties.getInputpayload());
		request.log().all();
		Response response = null;
		response = request.put(RestAssured.baseURI + RestAssured.basePath);
		GlobalProperties.setGlobalresponse(response);
		return response;
	}

	public RequestSpecification setHeaders() {
		// to bypass the ssl certificate issue->
		reqspec.setRelaxedHTTPSValidation();
		RequestSpecification request = RestAssured.given(reqspec.build());
		List<Header> headerlist = new ArrayList<Header>();
		GlobalProperties.getGlobalHeaders().forEach((key, value) -> headerlist.add(new Header(key, value)));
		Headers headers = new Headers(headerlist);
		return request.headers(headers);
	}
}
