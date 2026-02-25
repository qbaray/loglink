package com.loglink.enums;

/**
 * Enumeration containing session settings values
 * @author rdiaz
 *
 */
public enum SessionValue {

	LOGDOCSTEMPDIRNAME("logdocs"),
	TEMPDIRNAME("temp");
	
	private SessionValue(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
