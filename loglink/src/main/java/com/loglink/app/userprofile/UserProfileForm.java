package com.loglink.app.userprofile;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;

/**
 * Form for User Profile controller
 * @author rdiaz
 *
 */
@Named
@ViewScoped
public class UserProfileForm extends PageForm {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * First Name
	 */
	private String firstName;

	/**
	 * Last Name
	 */
	private String lastName;
	
	/**
	 * Email address
	 */
	private String email;
	
	/**
	 * User name
	 */
	private String userName;
	
	/**
	 * Password
	 */
	private String password;
	
	/**
	 * Re-entered password
	 */
	private String password2;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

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

	public String getPassword2() {
		return password2;
	}

	public void setPassword2(String password2) {
		this.password2 = password2;
	}		
}
