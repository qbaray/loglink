package com.loglink.app.logtypes;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.PageController;

/**
 * Controller class for in Modules functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class LogTypeController extends PageController {

	@Inject
	private LogTypeForm logTypeForm;
	
	@Override
	public void initializeForm() {
		if(logTypeForm.isInitialized()){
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
