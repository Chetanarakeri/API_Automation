package StepDefinations;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	
	@Before("@deleteplace")
	public void beforescenario() throws IOException {
		
		stepDefination m = new stepDefination();
		if(stepDefination.placeid == null) {
		m.add_place_payload("Arun", "English", "BTM 1st stage");
		m.user_calls_with_post_https_method("AddPlaceApi", "POST");
		m.verify_placeid_created_maps_to_using("Arun", "GetPlaceApi");
		}
		
		
	}
	
	
	
}
