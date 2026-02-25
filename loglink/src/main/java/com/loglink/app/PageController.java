package com.loglink.app;

import javax.ejb.Stateless;
import javax.inject.Inject;

import com.common.service.UtilService;
import com.loglink.enums.AppUrl;
import com.loglink.services.MessageService;
import com.loglink.services.UserService;

/**
 * Abstract Controller to all controllers
 * @author Rainier Diaz
 *
 */
@Stateless
public abstract class PageController {
	
	@Inject
	protected UserService userService;

	@Inject
	protected MessageService messageService;
	
	@Inject
	private UtilService utilService;
	
	public abstract void initializeForm();
	
	public abstract void refresh();
	
	/**
	 * Check whether user is logged in. If not, then redirect to login page
	 */
	protected boolean checkUserLoggedin(){
		boolean okContinue = true;
		if(!userService.isUserLoggedIn()){
			try{				
				utilService.redirectToURL(AppUrl.USER_LOGIN.getUrl());
				okContinue=false;
			}catch(Exception e){
				okContinue=false;
				messageService.addErrorMessage(e);
			}
		}
		
		return okContinue;
	}
}
