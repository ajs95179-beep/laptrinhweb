package laptrinhweb.controller;

import java.util.List;

import laptrinhweb.buildingsearchOutput.BuildingSearchOutput;
import laptrinhweb.buildingsearchinput.BuildingSearchInput;
import laptrinhweb.service.BuildingService;
import laptrinhweb.service.BuildingServiceImpl;

public class BuildingController {
	private  BuildingService buildingService =new BuildingServiceImpl();
	public List< BuildingSearchOutput> findBuilding(BuildingSearchInput buildingSearch){
		List<BuildingSearchOutput> results=buildingService.findBuilding(buildingSearch);
        return results;
}
}