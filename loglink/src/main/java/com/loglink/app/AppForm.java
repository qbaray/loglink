package com.loglink.app;

import java.io.Serializable;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 * Form containing App information
 * @author Rainier Diaz
 *
 */
@Named
@ViewScoped
public class AppForm implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final String version = "1.0.2";

	/**
	 * @return the version
	 */
	public String getVersion() {
		return version;
	}

}
