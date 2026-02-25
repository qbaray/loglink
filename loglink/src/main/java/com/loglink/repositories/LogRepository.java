package com.loglink.repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.joda.time.DateTime;

import com.common.service.UtilService;
import com.loglink.app.beans.LogStatusDisplayBean;
import com.loglink.producers.UserProducer;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.enums.AppSettings;
import com.loglinkJpa.model.enums.LogStatus;
import com.loglinkJpa.model.jpa.Log;
import com.loglinkJpa.model.jpa.SequenceId;

@Stateless
public class LogRepository extends AbstractRepository<Log, String> {

	@Inject	
	private UserProducer userProducer;
	
	@Inject
	private WorkLogRepository workLogRepository;
	
	@Inject
	private AppSession appSession;
		
	/**
	 * Get count of logs by status
	 * @param logStatus
	 * @return
	 */
	public int getCountByStatus(LogStatus logStatus){
		TypedQuery<Log> query = entityManager.createNamedQuery(Log.QUERY_FIND_ALL_BY_STATUS_FOR_COUNT, Log.class);
		query.setParameter(Log.PARAM_STATUS, logStatus);
		query.setParameter(Log.PARAM_USER, userProducer.getLoggedUser());
		List<Log> listLogs = query.getResultList();
		return listLogs.size();
	}
	
	/**
	 * Get Parent Log for the passed in Log
	 * @param childLog
	 * @return
	 * @throws Exception 
	 */
	public Log getParentLog(Log childLog){
		TypedQuery<Log> query = entityManager.createNamedQuery(Log.QUERY_FIND_PARENT, Log.class);
		query.setParameter(Log.PARAM_CURRENT_LOG, childLog);
		try{
			return getSingleResult(query).getParentLog();
		}catch(Exception e){
			return null;
		}
	}
	
	/**
	 * Get List of Logs for parent logs list
	 * @return
	 * @throws Exception 
	 */
	public List<Log> findAllForParentList() throws Exception{
		TypedQuery<Log> query = entityManager.createNamedQuery(Log.QUERY_FIND_ALL_FOR_PARENT_LIST, Log.class);
		query.setParameter(Log.PARAM_USER, userProducer.getLoggedUser());
		
		return getResultList(query);
	}
	
	/**
	 * Get List of Logs for parent logs list except current parent log
	 * @return
	 * @throws Exception 
	 */
	public List<Log> findAllForParentList(Log currentParentLog) throws Exception{
		TypedQuery<Log> query = entityManager.createNamedQuery(Log.QUERY_FIND_ALL_FOR_PARENT_LIST, Log.class);
		query.setParameter(Log.PARAM_USER, userProducer.getLoggedUser());
		query.setParameter(Log.PARAM_CURRENT_LOG, currentParentLog);
		
		List<Log> logList = getResultList(query);
		UtilService utilService = new UtilService();
		for(Log log: logList){
			log.setDescriptionContent(utilService.readTextFileContent(getLogDescriptionFileName(log), false));
		}
		
		return logList;
	}
	
	/**
	 * Get all children logs for the passed in Log
	 * @param log
	 * @return
	 * @throws Exception 
	 */
	public List<Log> findAllChildren(Log log) throws Exception{
		TypedQuery<Log> query = entityManager.createNamedQuery(Log.QUERY_FIND_CHILDREN, Log.class);		
		query.setParameter(Log.PARAM_PARENT_LOG, log);
		
		return getResultList(query);
	}
	
	/**
	 * Get all logs
	 * @return
	 * @throws Exception 
	 */
	public List<Log> findAllLogs() throws Exception{
		TypedQuery<Log> query = entityManager.createNamedQuery(Log.QUERY_FIND_ALL_LOGS, Log.class);		
		
		return getResultList(query);
	}
	
	/**
	 * Get all logs
	 * @return
	 * @throws Exception 
	 */
	public List<Log> findAllLogsByUserForSearch() throws Exception{
		TypedQuery<Log> query = entityManager.createNamedQuery(Log.QUERY_FIND_ALL_LOGS_BY_USER, Log.class);		
		
		query.setParameter(Log.PARAM_USER, userProducer.getLoggedUser());				
		
		List<Log> logList = getResultList(query);
		UtilService utilService = new UtilService();
		for(Log log: logList){
			log.setDescriptionContent(utilService.readTextFileContent(getLogDescriptionFileName(log), false));
		}
		
		return logList;
	}
	
	/**
	 * Get list of logs based on statuses selected to display
	 * @param logStatusDisplay
	 * @return
	 * @throws Exception 
	 */
	public List<Log> findByStatus(LogStatusDisplayBean logStatusDisplay) throws Exception{
		
		List<LogStatus> listStatus = new ArrayList<>();
		
		if(logStatusDisplay.isOpen()){
			listStatus.add(LogStatus.OPEN);			
		}
		
		if(logStatusDisplay.isHold()){
			listStatus.add(LogStatus.HOLD);
		}
		
		if(logStatusDisplay.isTesting()){
			listStatus.add(LogStatus.TESTING);
		}
		
		if(logStatusDisplay.isClosed()){
			listStatus.add(LogStatus.CLOSED);
		}
		
		if(!listStatus.isEmpty()){
		
			CriteriaBuilder cb = entityManager.getCriteriaBuilder();
			CriteriaQuery<Log> qry = cb.createQuery(Log.class);
			Root<Log> root = qry.from(Log.class);
			
			qry.select(root);
			
			root.fetch("module", JoinType.INNER);
			root.fetch("logType", JoinType.INNER);
			root.fetch("user", JoinType.INNER);
			root.fetch("customer", JoinType.INNER);
			root.fetch("assignedBy", JoinType.INNER);
			
			List<Predicate> predClauses = new ArrayList<>();
			predClauses.add(cb.equal(root.get("user"), userProducer.getLoggedUser()));				
			
			predClauses.add(root.get("status").in(listStatus));
			
			if(logStatusDisplay.getCustomer()!=null){
				predClauses.add(cb.equal(root.get("customer"), logStatusDisplay.getCustomer()));
			}
			
			if(logStatusDisplay.getModule()!=null){
				predClauses.add(cb.equal(root.get("module"), logStatusDisplay.getModule()));
			}
			
			if(logStatusDisplay.getLogType()!=null){
				predClauses.add(cb.equal(root.get("logType"), logStatusDisplay.getLogType()));
			}
			
			qry.where(predClauses.toArray(new Predicate[]{}));
			
			qry.orderBy(cb.desc(root.get("lastModified")));
			
			TypedQuery<Log> query = entityManager.createQuery(qry);
			
			List<Log> l = getResultList(query); 
			
			for(Log log: l){
				if(log.getParentLog() != null){
					log.getParentLog().prepareOriginal();
				}
				
				setupOpenTime(log);
			}
			
			return l;
		}else{
			return new ArrayList<Log>();
		}
	}
	
	/**
	 * Insert a new Log
	 */
	@Override
	public void save(Log element) throws Exception{
		if(element.getRefNumber() == null || element.getRefNumber().isEmpty()){
			element.setRefNumber(getRefNumber());
		}
		
		element.setId(generateEntityId(Log.class));
		
		element.setLastModified(appSession.getClientDateTime().toDate());
				
		//element.setDescriptionFileName(element.getId() + ".desc");
		
		super.save(element, true);
		UtilService utilService = new UtilService();
		utilService.copyTextToFile(getLogDescriptionFileName(element), element.getDescriptionContent(), true);
	}
	
	@Override
	public void update(Log newElement) throws Exception{
		newElement.setLastModified(appSession.getClientDateTime().toDate());
		super.update(newElement);
	}
	
	/*
	 * Get a new reference number based on the next Log ID
	 */
	private String getRefNumber() throws Exception{
		UtilService utilService = new UtilService();
		String tableName=utilService.getTableNameFromEntityClass(Log.class);
		String refNumber = null;
		
		TypedQuery<SequenceId> query = entityManager.createNamedQuery(SequenceId.QUERY_FIND_BY_TAG_NAME, SequenceId.class);
		query.setParameter(SequenceId.PARAM_TAG_NAME, tableName);
		
		try{
			SequenceId sequenceId = query.getSingleResult();
			refNumber = sequenceId.getChar1() + sequenceId.getChar2() + "-" + formatRefNumber(String.valueOf(sequenceId.getNumPart()+1));
		}catch(NoResultException e){
			refNumber = "AA-" + formatRefNumber("1");
		}		
		
		return refNumber;
	}
	
	/**
	 * Get a formatted reference number
	 * @param number
	 * @return
	 */
	private String formatRefNumber(String number){
		if(number.length()<5){
			while(number.length()<5){
				number = "0" + number;
			}
		}
		
		return number;
	}
	
	/**
	 * Get and setup open time
	 * @param log
	 * @throws Exception 
	 */
	public void setupOpenTime(Log log) throws Exception{
		log.setOpenTimeHHMMSS(workLogRepository.getOpenTimeHHMMSS(log));
	}
	
	/**
	 * Copy Description to file
	 * @throws Exception 
	 */
	public void copyToDescriptionFile(String descFilePath, Log log) throws Exception{		
		UtilService utilService = new UtilService();
		utilService.copyTextToFile(descFilePath, log.getDescriptionContent(), true);		
	}
	
	/**
	 * Copy Description to file
	 * @throws Exception 
	 */
	public void copyToDescriptionFileDeleteAfterCopiedAll(String descFilePath, Log log) throws Exception{
		UtilService utilService = new UtilService();
		utilService.copyTextToFile(descFilePath, log.getDescriptionFileName(), true);		
	}	
	
	
	/**
	 * Get an existing log description file name
	 * @param log
	 * @return
	 */
	public String getLogDescriptionFileNameDeletAfterCopying(Log log){
		String logsNotesPath = appSession.getAppSettings().get(AppSettings.LOGSNOTES).replace("\\", "/");	
		
		if(!logsNotesPath.endsWith("/")){
			logsNotesPath += "/";
		}
		
		logsNotesPath += log.getId() + "/";
		
		File fPath = new File(logsNotesPath);
		
		if(!fPath.exists()){
			fPath.mkdirs();
		}
		
		return logsNotesPath + log.getId() + ".desc";
	}	
	
	/**
	 * Get an existing log description file name
	 * @param log
	 * @return
	 */
	public String getLogDescriptionFileName(Log log){
		String logsNotesPath = appSession.getAppSettings().get(AppSettings.LOGSNOTES).replace("\\", "/");	
		
		if(!logsNotesPath.endsWith("/")){
			logsNotesPath += "/";
		}
		
		logsNotesPath += log.getId() + "/";
		
		File fPath = new File(logsNotesPath);
		
		if(!fPath.exists()){
			fPath.mkdirs();
		}
		
		return logsNotesPath + log.getId() + ".desc";
	}	
}
