package resources;

public enum  APIresources {
	
	
	
	AddPlaceApi("/maps/api/place/add/json"),
	
	GetPlaceApi("/maps/api/place/get/json"),
	
	DeletePlace("/maps/api/place/delete/json");
	
	private String resource;

	APIresources(String resource) {
		this.resource = resource;
		
	}
	
	public String GetResource() {
		return resource;
	}
	
	

}
