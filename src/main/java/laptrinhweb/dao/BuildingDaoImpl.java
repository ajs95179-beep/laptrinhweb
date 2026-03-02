package laptrinhweb.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import laptrinhweb.constant.SystemConstant;
import laptrinhweb.entity.BuildingEntity;
import laptrinhweb.utils.ConnectionUtil;
import laptrinhweb.utils.StringUtils;

public class BuildingDaoImpl implements BuildingDao {

	@Override
	public List<BuildingEntity> findBuilding(String name, Integer floorarea, String districtid, String ward,
			String street, Integer numberofbasement, String direction, String level, Integer rentprice,
			String buildingtype) {
		List<BuildingEntity> results = new ArrayList<>();
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			conn = ConnectionUtil.getConnection();
			stmt = conn.createStatement();

			StringBuilder query = new StringBuilder("SELECT * FROM building " + SystemConstant.ONE_EQUAL_ONE);

			if (!StringUtils.isNullOrEmpty(name)) {
				query.append(" AND name LIKE '%" + name + "%'");
				;
			}
			if (floorarea != null) {
				query.append(" AND floorarea LIKE'%" + floorarea + "%'");
			}
			if (!StringUtils.isNullOrEmpty(districtid)) {
				query.append(" AND districtid LIKE '%" + districtid + "%'");
			}
			if (!StringUtils.isNullOrEmpty(ward)) {
				query.append(" AND ward LIKE '%" + ward + "%'");
			}

			if (!StringUtils.isNullOrEmpty(street)) {
				query.append(" AND street LIKE '%" + street + "%'");
			}
			if (numberofbasement != null) {
				query.append(" AND numberofbasement = " + numberofbasement);
			}
			if (!StringUtils.isNullOrEmpty(direction)) {
				query.append(" AND direction LIKE '%" + direction + "%'");
			}
			if (!StringUtils.isNullOrEmpty(level)) {
				query.append(" AND level LIKE '%" + level + "%'");
			}
			if (rentprice != null) {
				query.append(" AND rentprice LIKE '%" + rentprice + "%'");
			}
			if (!StringUtils.isNullOrEmpty(buildingtype)) {
				query.append(" AND  buildingtype LIKE '%" + buildingtype + "%'");
			}
			System.out.println("SQL = " + query.toString());
			rs = stmt.executeQuery(query.toString());
			while (rs.next()) {
				BuildingEntity buildingEntity = new BuildingEntity();
				buildingEntity.setName(rs.getString("name"));
				buildingEntity.setFloorarea(rs.getInt("floorarea"));
				buildingEntity.setStreet(rs.getString("districtid"));
				buildingEntity.setWard(rs.getString("ward"));
				buildingEntity.setStreet(rs.getString("street"));
				buildingEntity.setNumberofbasement(rs.getInt("numberofbasement"));
				buildingEntity.setDirection(rs.getString("direction"));
				buildingEntity.setLevel(rs.getString("level"));
				buildingEntity.setRentprice(rs.getInt("rentprice"));
				buildingEntity.setBuildingtype(rs.getString("buildingtype"));
				results.add(buildingEntity);
			}

		} catch (SQLException e) {
			System.out.println("error:" + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				System.out.println("error:" + e.getMessage());
			}
		}

		return results;
	}

}
