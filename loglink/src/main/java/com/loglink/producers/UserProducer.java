package com.loglink.producers;

import java.io.Serializable;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;

import com.loglinkJpa.model.jpa.User;

/**
 * Producer for logged user
 * @author Rainier Diaz
 *
 */
@SessionScoped
public class UserProducer implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private User loggedUser;
	
	/**
	 * @return the loggedUser
	 */	
	public User getLoggedUser() {
		return loggedUser;
	}

	/**
	 * @param loggedUser the loggedUser to set
	 */
	public void setLoggedUser(User loggedUser) {
		this.loggedUser = loggedUser;
	}	
	
	@PostConstruct
	public void init() {		
		this.loggedUser = new User();
	}
}
