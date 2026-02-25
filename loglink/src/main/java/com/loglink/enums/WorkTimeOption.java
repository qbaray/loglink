package com.loglink.enums;

/**
 * Enumeration containing options for Work Time display screen
 * @author rdiaz
 *
 */
public enum WorkTimeOption {

	ALL("All"),
	CURRENT("Current");
	
	private WorkTimeOption(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
