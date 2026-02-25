package com.loglink.producers;

import java.io.Serializable;

import javax.annotation.Resource;
import javax.enterprise.context.SessionScoped;
import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.sql.DataSource;
import com.loglink.annotations.AppDataSource;


/**
 * Produces all necessary objects
 * @author Rainier Diaz
 *
 */
@SessionScoped
public class SessionProducer implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@PersistenceContext(unitName = "loglinkJPA")	
	private EntityManager entityManager;		
			
	@Resource(mappedName = "loglinkResource222")	
	private DataSource datasource;
	
	@Produces		
	@SessionScoped
	public EntityManager getEntityManager() {
		return entityManager;
	}	
		
	@Produces
	@SessionScoped
	@AppDataSource
	public DataSource getDataSource(){
		return this.datasource;
	}				
}
