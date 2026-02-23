package laptrinhweb.view;

import java.util.List;

import laptrinhweb.buildingsearchOutput.BuildingSearchOutput;
import laptrinhweb.buildingsearchinput.BuildingSearchInput;
import laptrinhweb.controller.BuildingController;

public class BuildingListView {
public static void main(String[] args) {
	String name= null;
	Integer floorarea =null ;
	String street=null;
	String districtid=null;
	String ward=null;
	Integer numberofbasement=null;
	String direction=null;
	String level=null;
	Integer rentprice=null;
	String role=null;
    String user=null;
	String renttype=null;
	BuildingSearchInput buildingSearch= new BuildingSearchInput();
	buildingSearch.setName(name);
	buildingSearch.setStreet(street);
	buildingSearch.setFloorarea(floorarea);
	buildingSearch.setWard(ward);
	buildingSearch.setDistrictid(districtid);
	buildingSearch.setNumberofbasement(numberofbasement);
	buildingSearch.setDirection(renttype);
	buildingSearch.setLevel(level);
	buildingSearch.setRentprice(rentprice);
	buildingSearch.setRole(role);
	buildingSearch.setUser(user);
	buildingSearch.setRenttype(renttype);
	
	
	BuildingController buildingController=new BuildingController();
	List< BuildingSearchOutput> buildings = buildingController.findBuilding(buildingSearch);
	for (BuildingSearchOutput item:buildings) {
		System.out.println(item.getName());
		System.out.println(item.getStreet());
		System.out.println(item.getDirection());
		System.out.println(item.getFloorarea());
		System.out.println(item.getNumberofbasement());
		System.out.println(item.getWard());
		System.out.println(item.getDistrictid());
		
	
	
}	
	
	
}
}
	

	



