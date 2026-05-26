package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import groovyjarjarantlr4.v4.misc.EscapeSequenceParsing.Result;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Utils {
	
	public static RequestSpecification request;
	
	public RequestSpecification requestspecs() throws IOException {
		
		if(request == null) {
		PrintStream log = new PrintStream(new FileOutputStream("loggin.html"));
		request = new RequestSpecBuilder().setBaseUri(getGlobalProperties("baseUrl"))
				.addQueryParam("key", "qaclick123")
				.addFilter(RequestLoggingFilter.logRequestTo(log))
				.addFilter(ResponseLoggingFilter.logResponseTo(log))
				.addHeader("Content-Type", "application/json\n").build();
		return request;} else
			return request;
		
		
	}
	
	public String getGlobalProperties(String Key) throws IOException {
		
		Properties prod = new Properties();
		
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/resources/global.properties");
		
		prod.load(fis);
		return prod.getProperty(Key);
		
		}
	
	public String getJsonpath(Response result  ,String key) {
		String res = result.asString();
		JsonPath js = new JsonPath(res);
		return js.get(key).toString();
		
	}
}
