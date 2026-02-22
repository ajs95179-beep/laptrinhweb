package laptrinhweb.view;

import java.util.List;

import laptrinhweb.buildingsearchOutput.BuildingSearchOutput;
import laptrinhweb.buildingsearchinput.BuildingSearchInput;
import laptrinhweb.controller.BuildingController;

public class BuildingListView {
public static void main(String[] args) {
	String name=null;
	String street=null;
	BuildingSearchInput buildingSearch= new BuildingSearchInput();
	buildingSearch.setName(name);
	buildingSearch.setStreet(street);
	BuildingController buildingController=new BuildingController();
	List< BuildingSearchOutput> buildings = buildingController.findBuilding(buildingSearch);
	for (BuildingSearchOutput item:buildings) {
		System.out.println(item.getName());
		System.out.println(item.getStreet());
	}
	
}	
	

	


}
