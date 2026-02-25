package com.loglink.services;

import javax.ejb.Stateless;
import javax.inject.Inject;

import com.loglink.producers.UserProducer;

/**
 * Service for User JPA class
 * @author Ray-Lptp
 *
 */
@Stateless
public class UserService {

	@Inject
	private UserProducer userProducer;
	
	/**
	 * Determine whether user is logged in
	 * @return
	 */
	public boolean isUserLoggedIn(){
		return userProducer.getLoggedUser()!=null && userProducer.getLoggedUser().isLoggedIn();
	}
}
