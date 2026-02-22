package laptrinhweb.service;

import java.util.ArrayList;
import java.util.List;

import laptrinhweb.buildingsearchOutput.BuildingSearchOutput;
import laptrinhweb.buildingsearchinput.BuildingSearchInput;
import laptrinhweb.dao.BuildingDao;
import laptrinhweb.dao.BuildingDaoImpl;
import laptrinhweb.entity.BuildingEntity;

public class BuildingServiceImpl implements BuildingService {

	
	
	@Override
	public List<BuildingSearchOutput> findBuilding(BuildingSearchInput buildingSearch) {
		BuildingDao buildingDao=new BuildingDaoImpl();
		List<BuildingSearchOutput> result= new ArrayList<>();
		List <BuildingEntity> entity=buildingDao.findBuilding(buildingSearch.getStreet(),buildingSearch.getName());
		for(BuildingEntity item :entity) {
			BuildingSearchOutput outputs=new BuildingSearchOutput();
			outputs.setName(item.getName());
			outputs.setStreet(item.getStreet());
			result.add(outputs);
			}
		return result;
	}
	
		
	}
	

