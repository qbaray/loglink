package com.loglink.app.register;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.apache.commons.lang3.ObjectUtils;

import com.common.service.UtilService;
import com.loglink.enums.AppUrl;
import com.loglink.interfaces.TransactionalController;
import com.loglink.repositories.UserRepository;
import com.loglink.services.MessageService;
import com.loglinkJpa.model.jpa.User;

/**
 * Controller for User registration
 * @author Ray-Lptp
 *
 */
@Named
@RequestScoped
public class RegisterController implements TransactionalController<User>{	

	@Inject
	private UserRepository userRepository;
	
	@Inject
	private RegisterForm registerForm;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private UtilService utilService;
	
	@Override
	public void save() {
		if(validatePasswords()){
			User user = createModelObject();
			
			try{
				userRepository.save(user);
				messageService.addInfoMessage("Registration completed successfully");				
				utilService.redirectToURL(AppUrl.HOME.getUrl());
			}catch(Exception e){
				messageService.addErrorMessage(e);				
			}
		}
	}

	private boolean validatePasswords(){
		if(ObjectUtils.notEqual(registerForm.getPassword(), registerForm.getPassword2())){
			messageService.addErrorMessage("Passwords must match");
			return false;
		}
		
		return true;
	}
	
	@Override
	public User createModelObject() {
		User user = User.createInstance(registerForm.getUserName(), 
										registerForm.getPassword(),
										registerForm.getFirstName(),
										registerForm.getLastName(),
										registerForm.getEmail());
		
		return user;
	}
}
