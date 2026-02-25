package com.loglink.enums;

/**
 * Enumeration containing needed application URLs
 * @author Ray
 *
 */
public enum AppUrl {

	USER_LOGIN("/loglink/pages/login/login.xhtml"),
	HOME("/loglink/pages/home/home.xhtml"),
	LOGS("/loglink/pages/logs/logs.xhtml");
	
	private AppUrl(String url){
		this.url = url;
	}
	
	private String url;
	
	public String getUrl(){
		return this.url;
	}
}
