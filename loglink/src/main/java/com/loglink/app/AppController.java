package com.loglink.app;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.enums.AppIcons;
import com.loglink.enums.DataTableSettings;
import com.loglink.enums.WorkTimeOption;
import com.loglink.producers.UserProducer;
import com.loglinkJpa.model.enums.LogStatus;

/**
 * Class to hanldle application scpecific situations
 * @author Rainier Diaz..
 *.s
 */
@Named
@RequestScoped
public class AppController {
		
	@Inject
	private UserProducer userProducer;
	
	/**
	 * Resolve user full name
	 * @return
	 */
	public String resolveUserFullName(){
		return userProducer.getLoggedUser()!=null?userProducer.getLoggedUser().getFullName():"";
	}
	
	/**
	 * Resolve whether to display or not a HTML component
	 * @return
	 */
	public String getDisplayedIfLogged(){
		return (userProducer.getLoggedUser()!=null && userProducer.getLoggedUser().isLoggedIn()?"block":"none");
	}
	
	/**
	 * Determine whether user is logged in
	 * @return
	 */
	public boolean isUserLoggedIn(){
		return userProducer.getLoggedUser()!=null && userProducer.getLoggedUser().isLoggedIn();
	}	
	
	/**
	 * Get package path to {@link AppIcons} enumeration
	 * @return
	 */
	public String getApplicationIconsPath(){
		return AppIcons.class.getName();
	}
	
	/**
	 * Get package path to {@link DataTableSettings} enumeration
	 * @return
	 */
	public String getDataTableSettingsPath(){
		return DataTableSettings.class.getName();
	}
	
	/**
	 * Get package path to {@link LogStatus} enumeration
	 * @return
	 */
	public String getLogStatusPath(){
		return LogStatus.class.getName();
	}
	
	/**
	 * Get path to Work Time Option enumeration
	 * @return
	 */
	public String getWorkTimeOptionPath(){
		return WorkTimeOption.class.getName();
	}
}
