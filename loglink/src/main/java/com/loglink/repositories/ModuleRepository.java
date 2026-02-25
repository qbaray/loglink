package com.loglink.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.loglink.producers.UserProducer;
import com.loglinkJpa.model.jpa.Module;

/**
 * Repository for Module JPA class
 * @author Ray
 *
 */
@Stateless
public class ModuleRepository extends AbstractRepository<Module, String> {

	@Inject	
	private UserProducer userProducer;
	
	/**
	 * Get all customers
	 * @return
	 * @throws Exception 
	 */
	public List<Module> findAll() throws Exception{
		TypedQuery<Module> query = entityManager.createNamedQuery(Module.QUERY_FIND_ALL, Module.class);
		query.setParameter(Module.PARAM_USER, userProducer.getLoggedUser());		
		
		return getResultList(query);
	}
}
