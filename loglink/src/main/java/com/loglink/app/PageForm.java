package com.loglink.app;

import java.io.Serializable;

public abstract class PageForm implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;		
	
	protected boolean initialized;	

	/**
	 * @return the initialized
	 */
	public boolean isInitialized() {
		return initialized;
	}

	/**
	 * @param initialized the initialized to set
	 */
	public void setInitialized(boolean initialized) {
		this.initialized = initialized;
	}			
}