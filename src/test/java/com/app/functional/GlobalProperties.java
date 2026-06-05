package com.app.functional;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import io.restassured.response.Response;

public class GlobalProperties {
	
	private static Map<String, String> globalHeaders = new HashMap<String, String>();
	private static Response globalresponse = null;
	private static File inputpayload = null;
	public static Map<String, String> getGlobalHeaders() {
		return globalHeaders;
	}
	public static void setGlobalHeaders(Map<String, String> globalHeaders) {
		GlobalProperties.globalHeaders = globalHeaders;
	}
	public static Response getGlobalresponse() {
		return globalresponse;
	}
	public static void setGlobalresponse(Response globalresponse) {
		GlobalProperties.globalresponse = globalresponse;
	}
	public static File getInputpayload() {
		return inputpayload;
	}
	public static void setInputpayload(File inputpayload) {
		GlobalProperties.inputpayload = inputpayload;
	}
	// add header
	public static void addGlobalHeaders(String key, String value) {
		globalHeaders.put(key, value);
	}
	public static void reset() {
		globalHeaders = new HashMap<String, String>();
		globalresponse = null;
		inputpayload = null;
	}
	
}
