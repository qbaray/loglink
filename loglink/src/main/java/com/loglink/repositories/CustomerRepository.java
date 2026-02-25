package com.loglink.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.loglink.producers.UserProducer;
import com.loglinkJpa.model.jpa.Customer;

/**
 * Repository for Customer JPA class
 * @author Ray
 *
 */
@Stateless
public class CustomerRepository extends AbstractRepository<Customer, String> {

	@Inject	
	private UserProducer userProducer;
	
	/**
	 * Get all customers
	 * @return
	 * @throws Exception 
	 */
	public List<Customer> findAll() throws Exception{
		TypedQuery<Customer> query = entityManager.createNamedQuery(Customer.QUERY_FIND_ALL, Customer.class);
		query.setParameter(Customer.PARAM_USER, userProducer.getLoggedUser());		
		
		return getResultList(query);
	}
}
