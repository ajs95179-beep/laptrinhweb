package laptrinhweb.service;

import java.util.List;

import laptrinhweb.buildingsearchOutput.BuildingSearchOutput;
import laptrinhweb.buildingsearchinput.BuildingSearchInput;

public interface BuildingService {
List<BuildingSearchOutput> findBuilding(BuildingSearchInput buildingSearch);
}
