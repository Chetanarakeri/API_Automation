package StepDefinations;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;
import java.io.IOException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIresources;
import resources.TestData;
import resources.Utils;

public class stepDefination extends Utils {
	
	RequestSpecification addplaceres;
	ResponseSpecification reponse;
	Response result;
	static String placeid;
	TestData data = new TestData(); 
	
	

	@Given("Add place payload {string} {string} {string}")
	public void add_place_payload(String name, String language, String address) throws IOException {
	    addplaceres =  given().spec(requestspecs())
				.body(data.addPlacePayload(name,language,address));
	}
	
	
	
	@When("User calls {string} with {string} https method")
	public void user_calls_with_post_https_method(String resource, String method) {
		
		APIresources resourceapi= APIresources.valueOf(resource);
		reponse = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		System.out.println(resource);
		if(method.equalsIgnoreCase("POST"))
		  result = addplaceres.when().post(resourceapi.GetResource());
		else if(method.equalsIgnoreCase("GET")) {
			result = addplaceres.when().get(resourceapi.GetResource());
		} 
		else if(method.equalsIgnoreCase("DELETE")) {
			result = addplaceres.when().delete(resourceapi.GetResource());
		}
			
		
	}
	
	
	
	@Then("API get success with status code {int}")
	public void api_get_success_with_status_code(Integer int1) {
	   assertEquals( result.statusCode(), 200);
	}
	
	
	
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String value) {
	    assertEquals(getJsonpath(result , key), value);
	    
	    }
	
	
	@Then("verify placeid created maps to {string} using {string}")
	public void verify_placeid_created_maps_to_using(String Expected_name, String resource) throws IOException {
		
		placeid = getJsonpath(result , "place_id");
		addplaceres= given().spec(requestspecs()).queryParam("place_id", placeid);
		user_calls_with_post_https_method( resource, "GET");
		String actual_name = getJsonpath(result , "name");
		assertEquals(actual_name, Expected_name);
		}

	@Given("Delete place payload")
	public void delete_place_payload() throws IOException {
		 addplaceres = given().spec(requestspecs()).body(data.deletePayload(placeid));
		
		
	    
	}



	
	
	
	
	
}
