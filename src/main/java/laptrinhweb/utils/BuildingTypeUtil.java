package laptrinhweb.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import laptrinhweb.constant.BuildingTypeConstant;

public class BuildingTypeUtil {
	public static String getType(String oldType){
		List<String> newTypes =new ArrayList<>();
		Map<String, String>mapType = initBuildingType();
		if( oldType !=null) {
			 for (String item:oldType.split(",")) {
		    String code =mapType.get(item);
		return String.join(",", newTypes);
	}
		}
	return null;
}

	public static Map<String ,String> initBuildingType(){
		Map<String,String> results=new HashMap<>();
		results.put(BuildingTypeConstant.NGUYEN_CAN_CODE, BuildingTypeConstant.NGUYEN_CAN_NAME);
		results.put(BuildingTypeConstant.NOI_THAT_CODE, BuildingTypeConstant.NOI_THAT_NAME);
		results.put(BuildingTypeConstant.TANG_TRET_CODE, BuildingTypeConstant.TANG_TRET_NAME);
			return results;
	}
}
