package com.loglink.app.home;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.PageController;
/**
 * Controller class for in Home functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class HomeController extends PageController{

	@Inject
	private HomeForm homeForm;
	
	@Override
	public void initializeForm() {
		if(homeForm.isInitialized()){
			return;
		}
		
		if(!checkUserLoggedin()){
			return;
		}
		
		refresh();
	}

	@Override
	public void refresh() {
		
	}	
}
