package com.loglink.app.login;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;

/**
 * Form class to handle login functionality
 * @author Ray-Lptp
 *
 */
@Named
@ViewScoped
public class LoginForm extends PageForm {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * User name
	 * 
	 */
	private String userName;
	
	/**
	 * Password
	 */
	private String password;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}	
}
