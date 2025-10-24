package com.omrbranch.globaldata;

import lombok.Data;

@Data
public class GlobalDatas { 
	private static GlobalDatas globalDatas;
	private int statusCode;
	private String logtoken;
	private int stateId;
	private int cityId;
	private String addressId;
	private String stateIdText;
	private String CityIdText;
	
	
	
	private GlobalDatas() {
		
	}
	public synchronized static GlobalDatas getGlobalDataInstance() {
		if (globalDatas==null) {
			globalDatas=new GlobalDatas();
		}
		return globalDatas;
	}

}

