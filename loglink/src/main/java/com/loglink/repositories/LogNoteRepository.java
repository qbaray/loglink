package com.loglink.repositories;

import java.io.File;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import org.joda.time.DateTime;

import com.common.service.UtilService;
import com.loglink.app.logs.LogForm;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.enums.AppSettings;
import com.loglinkJpa.model.jpa.Log;
import com.loglinkJpa.model.jpa.LogNote;

/**
 * Repository for Notes database transactions
 * @author Ray-Lptp
 *
 */
@Stateless
public class LogNoteRepository extends AbstractRepository<LogNote, String> {

	@Inject
	private LogRepository logRepository;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private AppSession appSession;
	
	/**
	 * Get all notes for the passed in Log
	 * @return
	 * @throws Exception 
	 */
	public List<LogNote> findAll(Log log) throws Exception{
		TypedQuery<LogNote> query = entityManager.createNamedQuery(LogNote.QUERY_FIND_ALL, LogNote.class);
		query.setParameter(LogNote.PARAM_LOG, log);
		
		List<LogNote> listNotes = getResultList(query);
		UtilService utilService = new UtilService();
		for(LogNote note: listNotes){
			String notePath = getLogNoteFileName(note);
			note.setNoteContent(utilService.readTextFileContent(notePath, false));
		}
		
		return listNotes;
	}
	
	/**
	 * Delete after notes are copied voer
	 * @param log
	 * @return
	 * @throws Exception
	 */
	public List<LogNote> findAllAll() throws Exception{
		TypedQuery<LogNote> query = entityManager.createNamedQuery(LogNote.QUERY_FIND_ALL_ALL, LogNote.class);		
		
		return getResultList(query);
	}
	
	@Override
	public void save(LogNote element) throws Exception{
		element.setId(generateEntityId(LogNote.class));
		
		//element.setNoteFileName(element.getId() + ".note");
		
		super.save(element);				
		UtilService utilService = new UtilService();
		utilService.copyTextToFile(getLogNoteFileName(element), element.getNoteContent(), true);
		
		if(logForm.getSelectedLog()!=null){
			logForm.getSelectedLog().setLastModified(appSession.getClientDateTime().toDate());
			logRepository.update(logForm.getSelectedLog());
		}
	}
	
	@Override
	public void update(LogNote newElement) throws Exception{
		super.update(newElement);
		UtilService utilService = new UtilService();
		utilService.copyTextToFile(getLogNoteFileName(newElement), newElement.getNoteContent(), true);
		
		if(logForm.getSelectedLog()!=null){
			logForm.getSelectedLog().setLastModified(appSession.getClientDateTime().toDate());
			logRepository.update(logForm.getSelectedLog());
		}
	}
	
	@Override
	public void remove(LogNote element) throws Exception{
		super.remove(element);
		
		if(!new File(getLogNoteFileName(element)).delete()){
			throw new Exception("Could not delete note file");
		}
		
		if(logForm.getSelectedLog()!=null){						
			logForm.getSelectedLog().setLastModified(appSession.getClientDateTime().toDate());
			logRepository.update(logForm.getSelectedLog());
		}
	}	
		
	/**
	 * Get an existing log note file name
	 * @param log
	 * @return
	 */
	public String getLogNoteFileNameDeleteAfterCopying(LogNote logNote){
		String logsNotesPath = appSession.getAppSettings().get(AppSettings.LOGSNOTES).replace("\\", "/");	
		
		if(!logsNotesPath.endsWith("/")){
			logsNotesPath += "/";
		}
		
		logsNotesPath += logNote.getLog().getId() + "/";
		
		File fPath = new File(logsNotesPath);
		
		if(!fPath.exists()){
			fPath.mkdirs();
		}
		
		return logsNotesPath + logNote.getId() + ".note";
	}
	
	/**
	 * Get an existing log note file name
	 * @param log
	 * @return
	 */
	public String getLogNoteFileName(LogNote logNote){
		String logsNotesPath = appSession.getAppSettings().get(AppSettings.LOGSNOTES).replace("\\", "/");	
		
		if(!logsNotesPath.endsWith("/")){
			logsNotesPath += "/";
		}
		
		logsNotesPath += logNote.getLog().getId() + "/";
		
		File fPath = new File(logsNotesPath);
		
		if(!fPath.exists()){
			fPath.mkdirs();
		}
		
		return logsNotesPath + logNote.getId() + ".note";
	}
	
	/**
	 * Copy Description to file
	 * @throws Exception 
	 */
	public void copyToLogNoteFile(String noteFilePath, LogNote logNote) throws Exception{
		UtilService utilService = new UtilService();
		utilService.copyTextToFile(noteFilePath, logNote.getNoteContent(), true);		
	}
	
	/**
	 * Copy Description to file
	 * @throws Exception 
	 */
	public void copyToLogNoteFileDeleteAfterCopiedAll(String noteFilePath, LogNote logNote) throws Exception{
		UtilService utilService = new UtilService();
		utilService.copyTextToFile(noteFilePath, logNote.getNoteFileName(), true);		
	}
}
