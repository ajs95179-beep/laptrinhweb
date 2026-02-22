package laptrinhweb.dao;

import java.util.List;

import laptrinhweb.entity.BuildingEntity;

public interface BuildingDao {
	List<BuildingEntity>findBuilding(String name, String street);

}
