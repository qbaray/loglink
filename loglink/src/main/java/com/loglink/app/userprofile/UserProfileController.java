package com.loglink.app.userprofile;

import java.util.Objects;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.formatteddata.Passwordx;
import com.loglink.interfaces.TransactionalController;
import com.loglink.producers.UserProducer;
import com.loglink.repositories.UserRepository;
import com.loglink.services.MessageService;
import com.loglink.services.RequestService;
import com.loglinkJpa.model.jpa.User;

/**
 * Controller to manage user profile updates
 * @author rdiaz
 *
 */
@Named
@RequestScoped
public class UserProfileController implements TransactionalController<User> {

	@Inject
	private UserProducer userProducer;
	
	@Inject
	private UserProfileForm userProfileForm;
	
	@Inject
	private UserRepository userRepository;
	
	@Inject
	private RequestService requestService;
	
	@Inject
	private MessageService messageService;
	
	@Override
	public void save() {
		User user = createModelObject();
		
		try{
			userRepository.update(user);
			userProducer.getLoggedUser().setFirstName(user.getFirstName());
			userProducer.getLoggedUser().setLastName(user.getLastName());
			userProducer.getLoggedUser().setEmail(user.getEmail());
			userProducer.getLoggedUser().setUserName(user.getUserName());
			requestService.sendParamOk(true);
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
			requestService.sendParamOk(false);
		}
		
	}
	
	/**
	 * Change user password
	 */
	public void updatePassword(){		
		try{
			validatePasswords();
			String encPassword =  new Passwordx(userProfileForm.getPassword()).getPasswordEncrypted();	
			userProducer.getLoggedUser().setPassword(encPassword);
			userRepository.update(userProducer.getLoggedUser());
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
		}
	}
	
	/**
	 * Validate Passwords
	 * @throws Exception 
	 */
	private void validatePasswords() throws Exception{
		if(!Objects.equals(userProfileForm.getPassword(), userProfileForm.getPassword2())){
			throw new Exception("Passwords must match");
		}
	}

	@Override
	public User createModelObject() {
		User user = userProducer.getLoggedUser().createCopy();
		user.setFirstName(userProfileForm.getFirstName());
		user.setLastName(userProfileForm.getLastName());
		user.setEmail(userProfileForm.getEmail());
		user.setUserName(userProfileForm.getUserName());
		return user;
	}

	/**
	 * Invoked when Manage Profile clicked
	 */
	public void onManageProfile(){
		userProfileForm.setFirstName(userProducer.getLoggedUser().getFirstName());
		userProfileForm.setLastName(userProducer.getLoggedUser().getLastName());
		userProfileForm.setEmail(userProducer.getLoggedUser().getEmail());
		userProfileForm.setUserName(userProducer.getLoggedUser().getUserName());
	}
}
