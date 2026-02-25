package com.loglinkJpa.model.enums;

/**
 * Enumeration containing Application settings
 * @author Ray
 *
 */
public enum AppSettings {

	LOGSDOCS("LOGSDOCS"),
	LOGSNOTES("LOGSNOTES");
	
	private AppSettings(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
