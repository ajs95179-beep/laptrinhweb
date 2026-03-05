package laptrinhweb.utils;

import java.util.ArrayList;
import java.util.List;

import laptrinhweb.constant.BuildingTypeConstant;

public class BuildingTypeUtil {
	public static String getType(String oldType){
		List<String> newTypes =new ArrayList<>();
	if( oldType !=null) {
	 for (String item:oldType.split(",")) {
		switch(item) {
		 case BuildingTypeConstant.NGUYEN_CAN_CODE:{
		 	newTypes.add(BuildingTypeConstant.NGUYEN_CAN_NAME);
		 	break;
		 	}
		 case BuildingTypeConstant.NOI_THAT_CODE:{
		 	newTypes.add(BuildingTypeConstant.NOI_THAT_NAME);
		 	break;
		 }
		 case BuildingTypeConstant.TANG_TRET_CODE:{
		 	newTypes.add(BuildingTypeConstant.TANG_TRET_NAME);
		 }
		 }
			}
	return String.join(",", newTypes);
	}
	return null;
	}
	}

