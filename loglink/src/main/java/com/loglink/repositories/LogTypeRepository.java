package com.loglink.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.loglink.producers.UserProducer;
import com.loglinkJpa.model.jpa.LogType;

/**
 * Repository for Log Type JPA class
 * @author Ray
 *
 */
@Stateless
public class LogTypeRepository extends AbstractRepository<LogType, String>{

	@Inject	
	private UserProducer userProducer;
	
	/**
	 * Get all customers
	 * @return
	 * @throws Exception 
	 */
	public List<LogType> findAll() throws Exception{
		TypedQuery<LogType> query = entityManager.createNamedQuery(LogType.QUERY_FIND_ALL, LogType.class);
		query.setParameter(LogType.PARAM_USER, userProducer.getLoggedUser());		
		
		return getResultList(query);
	}
}
