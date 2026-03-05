package laptrinhweb.service;

import java.util.ArrayList;
import java.util.List;

import laptrinhweb.buildingsearchOutput.BuildingSearchOutput;
import laptrinhweb.buildingsearchinput.BuildingSearchInput;
import laptrinhweb.dao.BuildingDao;
import laptrinhweb.dao.BuildingDaoImpl;
import laptrinhweb.entity.BuildingEntity;
import laptrinhweb.utils.BuildingTypeUtil;

public class BuildingServiceImpl implements BuildingService {
	BuildingDao buildingDao = new BuildingDaoImpl();

	@Override
	public List<BuildingSearchOutput> findBuilding(BuildingSearchInput buildingSearch) {

		List<BuildingSearchOutput> result = new ArrayList<>();
		List<BuildingEntity> entity = buildingDao.findBuilding(buildingSearch.getName(), buildingSearch.getFloorarea(),
				buildingSearch.getDistrict(), buildingSearch.getWard(), buildingSearch.getStreet(),
				buildingSearch.getNumberofbasement(), buildingSearch.getDirection(), buildingSearch.getLevel(),
				buildingSearch.getRentprice(), buildingSearch.getRenttype(),buildingSearch.getFullname());
		for (BuildingEntity item : entity) {
			BuildingSearchOutput outputs = new BuildingSearchOutput();
			if (item.getRenttype() != null && !item.getRenttype().isEmpty()) {
				String oldType = item.getRenttype();
				outputs.setRenttype(BuildingTypeUtil.getType(oldType));
				
				
				outputs.setName(item.getName());
				outputs.setFloorarea(item.getFloorarea());
				outputs.setDistrict(item.getDistrict());
				outputs.setWard(item.getWard());
				outputs.setStreet(item.getStreet());
				outputs.setNumberofbasement(item.getNumberofbasement());
				outputs.setDirection(item.getDirection());
				outputs.setLevel(item.getLevel());
				outputs.setRentprice(item.getRentprice());
				outputs.setFullname(item.getFullname());
				result.add(outputs);
			}
		}
		return result;

	}

}
