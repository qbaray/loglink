package com.loglink.repositories;

import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import org.joda.time.DateTime;

import com.common.beans.TimeHHMMSS;
import com.common.service.UtilService;
import com.loglink.producers.UserProducer;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.jpa.Log;
import com.loglinkJpa.model.jpa.WorkLog;

@Stateless
public class WorkLogRepository extends AbstractRepository<WorkLog, String>{

	@Inject	
	private UserProducer userProducer;
	
	@Inject
	private AppSession appSession;
	
	/**
	 * Get distinct list of work reasons for the passed in Log
	 * @param log
	 * @return
	 */
	public List<String> getDistinctWorkReasons(Log log){
		TypedQuery<String> query = entityManager.createNamedQuery(WorkLog.QUERY_FIND_DISTINCT_REASON, String.class);
		query.setParameter(WorkLog.PARAM_LOG, log);	
		
		List<String> resultList = query.getResultList();
		
		if(resultList.isEmpty()){
			resultList.add(log.getShortDescription());
		}
		
		return resultList;
	}
	
	/**
	 * Get a list of open working times
	 * @return
	 * @throws Exception 
	 */
	public List<WorkLog> findAllOpenNotRunning(Log log) throws Exception{
		TypedQuery<WorkLog> query = entityManager.createNamedQuery(WorkLog.QUERY_FIND_ALL_OPEN, WorkLog.class);
		query.setParameter(WorkLog.PARAM_LOG, log);				
		
		return getResultList(query);
	}
	
	/**
	 * Get a list of open working times for the passed in Dae
	 * @return
	 * @throws Exception 
	 */
	public List<WorkLog> findAllOpenNotRunningForDate(Log log, Date date) throws Exception{
		TypedQuery<WorkLog> query = entityManager.createNamedQuery(WorkLog.QUERY_FIND_ALL_OPEN_FOR_DATE, WorkLog.class);
		query.setParameter(WorkLog.PARAM_LOG, log);	
		query.setParameter(WorkLog.PARAM_START_DATE, date);
		
		return getResultList(query);
	}
	
	/**
	 * Get a list of open working times including currently running
	 * @return
	 * @throws Exception 
	 */
	public List<WorkLog> findAllOpenWithRunning(Log log) throws Exception{
		List<WorkLog> listWorkLog = findAllOpenNotRunning(log);
		
		TypedQuery<WorkLog> query2 = entityManager.createNamedQuery(WorkLog.QUERY_FIND_WORKING_FOR_LOG, WorkLog.class);
		query2.setParameter(WorkLog.PARAM_LOG, log);
		
		WorkLog workLog = getSingleResult(query2);
		
		if(workLog!=null){
			listWorkLog.add(workLog);
		}
		
		return listWorkLog;
	}
	
	/**
	 * Get a list of all working times
	 * @return
	 * @throws Exception 
	 */
	public List<WorkLog> findAllNotRunning(Log log) throws Exception{
		TypedQuery<WorkLog> query = entityManager.createNamedQuery(WorkLog.QUERY_FIND_ALL, WorkLog.class);
		query.setParameter(WorkLog.PARAM_LOG, log);
		
		return getResultList(query);
	}
	
	/**
	 * Get a list of all working times including currently running
	 * @return
	 * @throws Exception 
	 */
	public List<WorkLog> findAllWithRunning(Log log) throws Exception{
		List<WorkLog> listWorkLog = findAllNotRunning(log);
		
		TypedQuery<WorkLog> query2 = entityManager.createNamedQuery(WorkLog.QUERY_FIND_WORKING_FOR_LOG, WorkLog.class);
		query2.setParameter(WorkLog.PARAM_LOG, log);
		
		WorkLog workLog = getSingleResult(query2);
		
		if(workLog!=null){
			listWorkLog.add(workLog);
		}
		
		return listWorkLog;
	}
	
	/**
	 * Find working log
	 * @param log
	 * @return
	 * @throws Exception
	 */
	public WorkLog findWorking() throws Exception{
		TypedQuery<WorkLog> query = entityManager.createNamedQuery(WorkLog.QUERY_FIND_WORKING, WorkLog.class);
		query.setParameter(WorkLog.PARAM_USER, userProducer.getLoggedUser());
		
		WorkLog workLog = getSingleResult(query);
		
		if(workLog != null){
			workLog.getLog().prepareOriginal();
		}
		
		return workLog;
	}
	
	/**
	 * Get last work reason to default new started log's work reason
	 * @return
	 * @throws Exception 
	 */
	private String getLastWorkReason(Log log) throws Exception{
		TypedQuery<WorkLog> query = entityManager.createNamedQuery(WorkLog.QUERY_FIND_WORKING_FOR_REASON, WorkLog.class);
		query.setParameter(WorkLog.PARAM_LOG, log);
		
		List<WorkLog> listWorkLogs = getResultList(query);
		
		if(!listWorkLogs.isEmpty() && listWorkLogs.get(0).getWorkReason()!=null && !listWorkLogs.get(0).getWorkReason().isEmpty()){
			return listWorkLogs.get(0).getWorkReason();
		}else{
			return null;
		}
	}
	
	/**
	 * Register Time Started for the passed in log
	 * @param log
	 * @throws Exception 
	 */
	public void registerTimeStarted(Log log) throws Exception{
		DateTime today = appSession.getClientDateTime();
		
		WorkLog newWorkLog = WorkLog.createInstance(log);
		newWorkLog.setStartTime(today.toDate());
		
		String workReason = getLastWorkReason(log);
		if(workReason!=null){
			newWorkLog.setWorkReason(workReason);
		}
		
		save(newWorkLog);
	}
	
	/**
	 * Register Time Stopped for the passed in log
	 * @param log
	 * @throws Exception
	 */
	public void registerTimeStopped() throws Exception{
		DateTime today = appSession.getClientDateTime();				
		
		WorkLog workLog = findWorking();
		
		if(workLog != null){
			workLog.setStopTime(today.toDate());			
			update(workLog);
		}		
	}
	
	/**
	 * Get open time for the passed in log
	 * in format HH:MM:SS
	 * @param log
	 * @return
	 * @throws Exception 
	 */
	public String getOpenTimeHHMMSS(Log log) throws Exception{
		String openTime = null;
		
		List<WorkLog> listWorkLog = findAllOpenNotRunning(log);
		
		Long millisecs = 0L;
		
		for(WorkLog workLog: listWorkLog){
			millisecs += workLog.getStopTime().getTime() - workLog.getStartTime().getTime();
		}
		UtilService utilService = new UtilService();
		if(millisecs > 0){
			TimeHHMMSS timeHHMMSS = utilService.getHHMMSS(millisecs);
			openTime = timeHHMMSS.getFormattedTime();
		}
		
		return openTime;
	}	
}
