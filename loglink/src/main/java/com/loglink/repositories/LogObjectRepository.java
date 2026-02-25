package com.loglink.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.loglink.app.logs.LogForm;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.jpa.Log;
import com.loglinkJpa.model.jpa.LogObject;

/**
 * Repository for Objects repositories
 * @author Ray-Lptp
 *
 */
@Stateless
public class LogObjectRepository extends AbstractRepository<LogObject, String> {

	@Inject
	private LogRepository logRepository;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private AppSession appSession;
	
	/**
	 * Get all Objects for the passed in Log
	 * @param log
	 * @return
	 * @throws Exception 
	 */
	public List<LogObject> findAll(Log log) throws Exception{
		TypedQuery<LogObject> query = entityManager.createNamedQuery(LogObject.QUERY_FIND_ALL, LogObject.class);
		query.setParameter(LogObject.PARAM_LOG, log);
		
		return getResultList(query);
	}
	
	@Override
	public void save(LogObject element) throws Exception{
		super.save(element);
		
		if(logForm.getSelectedLog()!=null){
			logForm.getSelectedLog().setLastModified(appSession.getClientDateTime().toDate());
			logRepository.update(logForm.getSelectedLog());
		}
	}
	
	@Override
	public void update(LogObject newElement) throws Exception{
		super.update(newElement);
		
		if(logForm.getSelectedLog()!=null){
			logForm.getSelectedLog().setLastModified(appSession.getClientDateTime().toDate());
			logRepository.update(logForm.getSelectedLog());
		}
	}
	
	@Override
	public void remove(LogObject element) throws Exception{
		super.remove(element);
		
		if(logForm.getSelectedLog()!=null){
			logForm.getSelectedLog().setLastModified(appSession.getClientDateTime().toDate());
			logRepository.update(logForm.getSelectedLog());
		}
	}
}
