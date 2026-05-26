package resources;

import java.util.ArrayList;
import java.util.List;

import Pojo.Addplace;
import Pojo.Location;

public class TestData {
	
	
	public Addplace addPlacePayload(String name, String language, String address)
	{
		
		
		Addplace a = new Addplace();
		a.setAccuracy(50);
		a.setAddress(address);
		a.setName(name);
		a.setLanguage(language);
		a.setPhone_number("989028498480");
		a.setWebsite("www.rahulsheety.com");
		
		List<String> types = new ArrayList<String>();
		types.add("shoe park");
		types.add("shop");
		
		Location l = new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		
		
		a.setTypes(types);
		a.setLocation(l);
		return a ;
	}
	
	public String deletePayload(String Placeid) {
		return "{ \"place_id\":\""+Placeid+"\"}" ;
	}

}
