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

public class BuildingDaoImpl  implements BuildingDao{

	@Override
	public List<BuildingEntity> findBuilding(String name, String street) {
	    List<BuildingEntity> results = new ArrayList<>();
	    Connection conn = null;
	    Statement stmt = null;
	    ResultSet rs = null;

	    try {
	        conn = ConnectionUtil.getConnection();
	        stmt = conn.createStatement();

	        StringBuilder query = new StringBuilder(
	            "SELECT * FROM building " + SystemConstant.ONE_EQUAL_ONE);

	        if (!StringUtils.isNullOrEmpty(name)) {
	        	query.append(" AND product_name LIKE '%" + name + "%'");;
	        }

	        if (!StringUtils.isNullOrEmpty(street)) {
	            query.append(" AND street LIKE '%" + street + "%'");
	        }

	        rs = stmt.executeQuery(query.toString());

	        while (rs.next()) {
	            BuildingEntity buildingEntity = new BuildingEntity();
	            buildingEntity.setName(rs.getString("name"));
	            buildingEntity.setStreet(rs.getString("street"));
	            results.add(buildingEntity);
	        }

	    } catch (SQLException e) {
	        System.out.println("error:" + e.getMessage());
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (stmt != null) stmt.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            System.out.println("error:" + e.getMessage());
	        }
	    }

	    return results; 
	}
		
	}
	

	
	

