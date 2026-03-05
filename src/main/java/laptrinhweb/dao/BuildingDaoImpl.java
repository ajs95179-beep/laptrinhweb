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
	public List<BuildingEntity> findBuilding(String name, Integer floorarea,String district, String ward,
			String street, Integer numberofbasement, String direction, String level, Integer rentprice,
			 String renttype ,String fullname) {
		List<BuildingEntity> results = new ArrayList<>();
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			conn = ConnectionUtil.getConnection();
			stmt = conn.createStatement();
			StringBuilder query = new StringBuilder();
            query.append("SELECT b.*, ");
			query.append("d.name AS district_name, ");
			query.append("r.code AS code_01, ");
			query.append("u.fullname as fullname ");
            query.append("FROM building b ");
            query.append("LEFT JOIN assignmentbuilding asmb ON b.id = asmb.buildingid ");
            query.append("LEFT JOIN user u ON asmb.staffid = u.id ");
            query.append("JOIN district d ON b.districtid = d.id ");
            query.append("LEFT JOIN buildingrenttype bt ON b.id = bt.buildingid ");
            query.append("LEFT JOIN renttype r ON bt.renttypeid = r.id ");
			
            query.append("WHERE 1=1 ");
			if (!StringUtils.isNullOrEmpty(name)) {
			    query.append(" AND b.name LIKE '%" + name + "%'");
			}

			if (floorarea != null) {
			    query.append(" AND b.floorarea = " + floorarea);
			}
            if (!StringUtils.isNullOrEmpty(ward)) {
			    query.append(" AND b.ward LIKE '%" + ward + "%'");
			}

			if (!StringUtils.isNullOrEmpty(street)) {
			    query.append(" AND b.street LIKE '%" + street + "%'");
			}

			if (numberofbasement != null) {
			    query.append(" AND b.numberofbasement = " + numberofbasement);
			}

			if (!StringUtils.isNullOrEmpty(direction)) {
			    query.append(" AND b.direction LIKE '%" + direction + "%'");
			}

			if (!StringUtils.isNullOrEmpty(level)) {
			    query.append(" AND b.level LIKE '%" + level + "%'");
			}

			if (rentprice != null) {
			    query.append(" AND b.rentprice = " + rentprice);
			}
			if (!StringUtils.isNullOrEmpty(renttype)) {
			    query.append(" AND r.code LIKE '%" + renttype + "%'");
			}
			if (!StringUtils.isNullOrEmpty(fullname)) {
			    query.append(" AND u.fullname LIKE '%" + fullname + "%'");
			}
			System.out.println("SQL = " + query.toString());
			rs = stmt.executeQuery(query.toString());
			while (rs.next()) {
			    BuildingEntity buildingEntity = new BuildingEntity();

			    buildingEntity.setName(rs.getString("name"));
			    buildingEntity.setDistrict(rs.getString("district_name"));
			    buildingEntity.setFloorarea(rs.getInt("floorarea"));
			    buildingEntity.setWard(rs.getString("ward"));
			    buildingEntity.setStreet(rs.getString("street"));
			    buildingEntity.setNumberofbasement(rs.getInt("numberofbasement"));
			    buildingEntity.setDirection(rs.getString("direction"));
			    buildingEntity.setLevel(rs.getString("level"));
			    buildingEntity.setRentprice(rs.getInt("rentprice"));
			    buildingEntity.setRenttype(rs.getString("code_01"));
			    buildingEntity.setFullname(rs.getString("fullname"));
			    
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
