package com.loglink.app.checkoutConditions;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.PageController;

/**
 * Controller class for CheckoutConditions functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class CheckoutConditionController extends PageController{
	@Inject
	private CheckoutConditionForm checkoutConditionForm;
	
	@Override
	public void initializeForm() {
		if(checkoutConditionForm.isInitialized()){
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
