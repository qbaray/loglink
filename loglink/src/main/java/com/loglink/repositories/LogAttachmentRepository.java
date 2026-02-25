package com.loglink.repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;

import com.common.service.UtilService;
import com.loglink.app.beans.LogAttachmentBean;
import com.loglink.app.logs.LogForm;
import com.loglink.enums.SessionValue;
import com.loglink.producers.UserProducer;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.enums.AppSettings;

/**
 * Repository for Log Attachment functionalities
 * @author rdiaz
 *
 */
@Stateless
public class LogAttachmentRepository {

	@Inject
	private UserProducer userProducer;
	
	@Inject
	private AppSession appSession;
	
	@Inject
	private LogForm logForm;
	
	public List<LogAttachmentBean> findAll() throws Exception{		
		List<LogAttachmentBean> listAtachs = new ArrayList<>();
		UtilService utilService = new UtilService();
		String currDir = utilService.getCurrentDirectory();
		String tempLogDocsDir = currDir + SessionValue.TEMPDIRNAME.getValue() + "/" + SessionValue.LOGDOCSTEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId();		
		
		File dTemp = new File(tempLogDocsDir);
		
		if(dTemp.exists()){		
			utilService.emptyDirectory(tempLogDocsDir);
		}else{
			if(!dTemp.mkdirs()){
				throw new Exception("Get files list. Could not create directory " + dTemp.getPath());
			}
		}
		
		String logsDocs = appSession.getAppSettings().get(AppSettings.LOGSDOCS).replace("\\", "/");
		
		if(!logsDocs.endsWith("/")){
			logsDocs += "/";
		}
		
		File logDir = new File(logsDocs + logForm.getSelectedLog().getId());
		
		if(logDir.exists()){
			for(File file: logDir.listFiles()){
				listAtachs.add(new LogAttachmentBean(file));
			}
		}		
		
		if(!listAtachs.isEmpty()){
			utilService.copyAllFiles(logDir.getPath(), tempLogDocsDir, false);
		}		
		
		return listAtachs;
	}
}
