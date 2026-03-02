package laptrinhweb.entity;

public class RentareaEntity {
Long id ;
int value;
Long buildingid;
String createddate;
String modifieddate;
String createdby;
String modifiledby;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public int getValue() {
	return value;
}
public void setValue(int value) {
	this.value = value;
}
public Long getBuildingid() {
	return buildingid;
}
public void setBuildingid(Long buildingid) {
	this.buildingid = buildingid;
}
public String getCreateddate() {
	return createddate;
}
public void setCreateddate(String createddate) {
	this.createddate = createddate;
}
public String getModifieddate() {
	return modifieddate;
}
public void setModifieddate(String modifieddate) {
	this.modifieddate = modifieddate;
}
public String getCreatedby() {
	return createdby;
}
public void setCreatedby(String createdby) {
	this.createdby = createdby;
}
public String getModifiledby() {
	return modifiledby;
}
public void setModifiledby(String modifiledby) {
	this.modifiledby = modifiledby;
}
}
