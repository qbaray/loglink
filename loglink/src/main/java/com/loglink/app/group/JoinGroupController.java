package com.loglink.app.group;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.PageController;

/**
 * Controller class for JoinGroup functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class JoinGroupController extends PageController{

	@Inject
	private JoinGroupForm joinGroupForm;
	
	@Override
	public void initializeForm() {
		if(joinGroupForm.isInitialized()){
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
