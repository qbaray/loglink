package com.loglink.app.modules;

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
public class ModuleController extends PageController {

	@Inject
	private ModuleForm moduleForm;
	
	@Override
	public void initializeForm() {
		if(moduleForm.isInitialized()){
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
