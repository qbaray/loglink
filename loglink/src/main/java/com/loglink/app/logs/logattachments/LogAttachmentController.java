package com.loglink.app.logs.logattachments;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.FileUploadEvent;

import com.common.service.FileUploaderService;
import com.common.service.UtilService;
import com.loglink.app.beans.LogAttachmentBean;
import com.loglink.app.logs.LogForm;
import com.loglink.enums.DocumentExtension;
import com.loglink.enums.SessionValue;
import com.loglink.producers.UserProducer;
import com.loglink.repositories.LogRepository;
import com.loglink.services.MessageService;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.enums.AppSettings;
import com.loglinkJpa.model.jpa.Log;
/**
 * Controller class for Log Attachments functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class LogAttachmentController{

	@Inject
	private LogAttachmentForm logAttachmentForm;
	
	@Inject
	private AppSession appSession;
	
	@Inject
	private LogRepository logRepository;
	
	@Inject
	private FileUploaderService fileUploaderService;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private UserProducer userProducer;
	
	@Inject
	private LogAttachmentDataTable logAttachmentDataTable;

	/**
	 * Temporary method to copy all files to new directory
	 */
	public void copyFiles(){
		//NEW PATH: /home/mias/apps/loglink/uploads/logsdocs/
		String oldPath = "/home/mias/apps/gplog/uploads/logsdocs/";
		//String oldPath = "C:\\temp\\uploads\\logsdocs\\";
		
		oldPath = oldPath.replace("\\", "/");
		
		if(!oldPath.endsWith("/")){
			oldPath += "/";
		}
		
		String logsDocs = appSession.getAppSettings().get(AppSettings.LOGSDOCS).replace("\\", "/");
		
		if(!logsDocs.endsWith("/")){
			logsDocs += "/";
		}				
		
		UtilService utilService = new UtilService();
		
		try{
			utilService.emptyDirectory(logsDocs);
			
			List<Log> listLogs = logRepository.findAllLogs();
			
			for(Log log: listLogs){				
				if(utilService.fileExists(oldPath + log.getId())){
					if(utilService.fileExists(oldPath + log.getId() + "/imgs")){
						utilService.copyAllFiles(oldPath + log.getId() + "/imgs", logsDocs + log.getId(), true);
					}
					if(utilService.fileExists(oldPath + log.getId() + "/docs")){
						utilService.copyAllFiles(oldPath + log.getId() + "/docs", logsDocs + log.getId(), true);
					}
				}								
			}
			
			logAttachmentForm.setOutputLabelText("Done");
		}catch(Exception e){
			logAttachmentForm.setOutputLabelText(e.toString());
		}		
	}
	
	/**
	 * Upload selected files
	 * @param event
	 */
	public void uploadFiles(FileUploadEvent event){
		fileUploaderService.setFile(event.getFile());
		String logsDocs = appSession.getAppSettings().get(AppSettings.LOGSDOCS).replace("\\", "/");
		
		if(!logsDocs.endsWith("/")){
			logsDocs += "/";
		}
		
		File logDir = new File(logsDocs + logForm.getSelectedLog().getId());
		if(!logDir.exists()){
			logDir.mkdirs();
		}
		
		String logDirPath = logDir.getPath().replace("\\", "/");
		
		if(!logDirPath.endsWith("/")){
			logDirPath += "/";
		}
		
		UtilService utilService = new UtilService();
		
		try{
			fileUploaderService.copyToFile(logDirPath + event.getFile().getFileName());
			String currDir = utilService.getCurrentDirectory();
			String tempLogDocsDir = currDir + SessionValue.TEMPDIRNAME.getValue() + "/" + SessionValue.LOGDOCSTEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId()+ "/";
			utilService.copyFile(logDirPath + event.getFile().getFileName(), tempLogDocsDir + event.getFile().getFileName(), true);
			if(logAttachmentDataTable.getValues()==null){
				logAttachmentDataTable.setValues(new ArrayList<LogAttachmentBean>());
			}
			logAttachmentDataTable.getValues().add(new LogAttachmentBean(new File(tempLogDocsDir + event.getFile().getFileName())));
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Resolve image to display
	 * @param filePath
	 * @return
	 */
	public String resolveImageToDisplay(String filePath){
		String tempLogDocsDir = SessionValue.TEMPDIRNAME.getValue() + "/" + SessionValue.LOGDOCSTEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId();
		
		UtilService utilService = new UtilService();
		
		String fileExtension = utilService.getFileExtension(filePath);
		
		DocumentExtension docExt = DocumentExtension.getKnownExtension(fileExtension);
		
		if(docExt!=null){
			if(DocumentExtension.isKnownImage(fileExtension)){
				return tempLogDocsDir + "/" + new File(filePath).getName();
			}
			
			return "resources/images/" + docExt.getSourceFileName();
		}				
		
		return "resources/images/file-empty-128.png";
	}
	
	/**
	 * Get the path relative to the URL
	 * @return
	 */
	public String resolveURLFilePath(String filePath){
		String tempLogDocsDir = SessionValue.TEMPDIRNAME.getValue() + "/" + SessionValue.LOGDOCSTEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId();
		return tempLogDocsDir + "/" + new File(filePath).getName();
	}
	
	/**
	 * Delete attached file
	 * @param filePath
	 */
	public void deleteFile(String filePath){
		File fDelete = new File(filePath);
		UtilService utilService = new UtilService();
		String currDir = utilService.getCurrentDirectory();
		String tempLogDocsDir = currDir + SessionValue.TEMPDIRNAME.getValue() + "/" + SessionValue.LOGDOCSTEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId()+ "/";
		File urlFile = new File(tempLogDocsDir + fDelete.getName());				
		
		int fileIndex = findDocumentIndex(filePath);
		
		if(fileIndex >= 0){
			logAttachmentDataTable.getValues().remove(fileIndex);
			fDelete.delete();
			urlFile.delete();
		}else{
			messageService.addErrorMessage("Could not find file to delete");
		}
	}
	
	/**
	 * Get document index in list of attachments
	 * @return
	 */
	private int findDocumentIndex(String filePath){
		int i=0;
		for(LogAttachmentBean logAttch: logAttachmentDataTable.getValues()){
			if(logAttch.getFilePath().equals(filePath)){
				return i;
			}
			i++;
		}
		
		return -1;
	}
}
