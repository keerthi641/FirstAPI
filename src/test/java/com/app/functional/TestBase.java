package com.app.functional;

import io.restassured.builder.RequestSpecBuilder;

public class TestBase {
	
	public RequestSpecBuilder reqspec = new RequestSpecBuilder();
	

	// to handle the proxy
	public void handleproxy() {
		String proxy = "http.1234.";
		String portnum="8000";
		if(proxy != null && portnum != null ) {
			reqspec.setProxy(proxy,Integer.valueOf(portnum));
		}
	}
	
	
}
