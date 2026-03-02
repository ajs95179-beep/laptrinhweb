package laptrinhweb.dao;

import java.util.List;

import laptrinhweb.entity.BuildingEntity;

public interface BuildingDao {
	List<BuildingEntity>findBuilding(
			String name,
			Integer floorarea,
		    String districtid,
			String ward,
			String street,
			Integer numberofbasement,
			String direction,
			String level,
			Integer rentprice,
			String buildingtype
			);

};
