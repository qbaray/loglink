package com.loglink.repositories;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.common.formatteddata.Passwordx;
import com.loglink.producers.UserProducer;
import com.loglinkJpa.model.jpa.User;

@Stateless
public class UserRepository extends AbstractRepository<User, String> {
	
	@Inject	
	private UserProducer userProducer;
	
	/**
	 * Validate user name and password
	 * @param username
	 * @param password
	 * @throws Exception
	 */
	public void validateUser(String username, String password) throws Exception{
		String encPassword =  new Passwordx(password).getPasswordEncrypted();						
		
		try{			
			userProducer.setLoggedUser(findByUsernamePassword(username, encPassword));
			if(userProducer.getLoggedUser()!=null){
				userProducer.getLoggedUser().setLoggedIn(true);
			}else{
				throw new Exception("Invalid username or password");
			}
		}catch(Exception e){
			throw e;
		}
	}
	
	/**
	 * Get user by user name and password
	 * @param username
	 * @param password
	 * @return
	 * @throws Exception
	 */
	private User findByUsernamePassword(String username, String password) throws Exception{
		TypedQuery<User> query = entityManager.createNamedQuery(User.QUERY_FIND_BY_USERNAME_PASSWORD, User.class);
		query.setParameter(User.PARAM_USERNAME, username);
		query.setParameter(User.PARAM_PASSWORD, password);
		
		return getSingleResult(query);		
	}
	
	@Override
	public void save(User user) throws Exception {
		user.setPassword(new Passwordx(user.getPassword()).getPasswordEncrypted());
		try{
			super.save(user, false);
			userProducer.setLoggedUser(user);
			userProducer.getLoggedUser().setLoggedIn(true);
			saveAuditInsert(user);
		}catch(Exception e){
			String errMesg = e.getMessage()!=null?e.getMessage():e.toString();
			if(errMesg.toLowerCase().contains("idx_username")){
				errMesg = "User name already exists";
			}
			throw new Exception(errMesg);
		}
	}
}
