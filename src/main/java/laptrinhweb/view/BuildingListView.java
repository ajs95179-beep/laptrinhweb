package laptrinhweb.view;

import java.util.List;

import laptrinhweb.buildingsearchOutput.BuildingSearchOutput;
import laptrinhweb.buildingsearchinput.BuildingSearchInput;
import laptrinhweb.controller.BuildingController;

public class BuildingListView {

    public static void main(String[] args) {

        
        BuildingSearchInput buildingSearch = new BuildingSearchInput();

        buildingSearch.setName(null);
        buildingSearch.setFloorarea(null);
        buildingSearch.setStreet(null);
        buildingSearch.setWard(null);
        buildingSearch.setDistrict(null);
        buildingSearch.setDirection(null);  
        buildingSearch.setNumberofbasement(null);
        buildingSearch.setLevel(null);
        buildingSearch.setRentprice(null);
        buildingSearch.setRenttype(null);
        buildingSearch.setFullname(null);
        BuildingController buildingController = new BuildingController();
        List<BuildingSearchOutput> buildings = 
                buildingController.findBuilding(buildingSearch);
        for (BuildingSearchOutput item : buildings) {
            System.out.println("Name: " + item.getName());
            System.out.println("Floor Area: " + item.getFloorarea());
            System.out.println("Ward: " + item.getWard());
            System.out.println("District: " + item.getDistrict());
            System.out.println("Direction: " + item.getDirection());
            System.out.println("Street: " + item.getStreet());
            System.out.println("Number Of Basement: " + item.getNumberofbasement());
            System.out.println("Level: " + item.getLevel());
            System.out.println("Rent Price: " + item.getRentprice());
            System.out.println(" renttype:" + item.getRenttype());
            System.out.println("fullname:" + item.getFullname());
  
        }

        if (buildings.isEmpty()) {
            System.out.println("No building found!");
        }
    }
}