package com.loglink.enums;

/**
 * Enumeration containing styles for Log Description Editor
 * @author rdiaz
 *
 */
public enum LogDescriptionEditorStyle {

	CLASSNOCONTROLS("log-desc-editor-no-controls"),
	CLASSWITHCONTROLS("log-desc-editor-with-controls");
	
	private LogDescriptionEditorStyle(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
