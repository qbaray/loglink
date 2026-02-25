package com.loglink.app.customer;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.PageController;

/**
 * Controller class for Customers functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class CustomerController extends PageController {

	@Inject
	private CustomerForm customerForm;
	
	@Override
	public void initializeForm() {
		if(customerForm.isInitialized()){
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
