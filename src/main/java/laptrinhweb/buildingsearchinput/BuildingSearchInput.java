package laptrinhweb.buildingsearchinput;

public class BuildingSearchInput {

    private String name;
    private Integer floorarea;
    private String ward;
    private String street;
    private Integer numberofbasement;
    private String direction;
    private String level;
    private Integer rentprice;
    private String buildingtype; 
    private String district;
    private String renttype;
    private String fullname;

    public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getRenttype() {
		return renttype;
	}

	public void setRenttype(String renttype) {
		this.renttype = renttype;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public Integer getFloorarea() {
        return floorarea;  
    }

    public void setFloorarea(Integer floorarea) {
        this.floorarea = floorarea;
    }
    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public Integer getNumberofbasement() {
        return numberofbasement;   
    }

    public void setNumberofbasement(Integer numberofbasement) {
        this.numberofbasement = numberofbasement;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Integer getRentprice() {
        return rentprice;   
    }

    public void setRentprice(Integer rentprice) {
        this.rentprice = rentprice;
    }

    public String getBuildingtype() {
        return buildingtype;
    }

    public void setBuildingtype(String buildingtype) {
        this.buildingtype = buildingtype;
    }
}