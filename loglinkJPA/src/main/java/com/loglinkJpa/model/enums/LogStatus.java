package com.loglinkJpa.model.enums;

/**
 * Enumeration for Log Status  
 * @author Ray-Lptp
 *
 */
public enum LogStatus {
	OPEN("Open", "O"),
	CLOSED("Closed", "X"),	
	HOLD("Hold", "H"),
	TESTING("Testing", "T");
	
	private LogStatus(String value, String repChar){
		this.value = value;
		this.repChar = repChar;
	}
	
	private String value;
	
	private String repChar;
	
	public String getValue(){
		return this.value;
	}
	
	public String getRepChar(){
		return this.repChar;
	}
}
