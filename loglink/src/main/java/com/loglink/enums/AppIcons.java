package com.loglink.enums;

/**
 * Application icons
 * @author Rainier Diaz
 *
 */
public enum AppIcons {

	NEW("fa fa-file-text-o"),
	REFRESH("fa fa-refresh"),
	EDIT("fa fa-pencil"),
	DELETE("fa fa-trash"),
	AUDIT("fa fa-list"),	
	OK("fa fa-check"),
	CANCEL("fa fa-times-circle"),	
	SEARCH("fa fa-search"),
	START_TIMER("start-log-16"),
	STOP_TIMER("stop-log-16"),
	SAVE("fa fa-floppy-o"),
	FILTER("fa fa-filter"),
	MAXIMIZE("fa fa-external-link");
	
	private AppIcons(String icon){
		this.icon = icon;
	}
	
	private String icon;
	
	public String getIcon(){
		return icon;
	}
}
