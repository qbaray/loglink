package com.loglink.app.logs;

import java.text.ParseException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.interfaces.TransactionalController;
import com.loglink.producers.UserProducer;
import com.loglink.repositories.LogRepository;
import com.loglink.services.MessageService;
import com.loglink.services.RequestService;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.jpa.Log;

/**
 * Controller class for Log class functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class EditLogController implements TransactionalController<Log> {

	@Inject
	private EditLogForm editLogForm;
	
	@Inject
	private UserProducer userProducer;
	
	@Inject
	private LogRepository logRepository;
		
	@Inject
	private RequestService requestService;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private AppSession appSession;		
	
	@Inject
	private LogForm logForm;
	
	
	@Override
	public void save() {				
		try{					
			Log newLog = createModelObject();
			
			logRepository.save(newLog);		
			logForm.setSelectedLog(newLog);
			newLog.setWorking(false);
			editLogForm.getParentController().refresh();
			editLogForm.getParentController().loadDetails();
			
			requestService.sendParamOk(true);
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
			requestService.sendParamOk(false);
		}
	}

	@Override
	public Log createModelObject() throws ParseException {		
		Log newLog = Log.createInstance(editLogForm.getRefNumber(), 
				editLogForm.getDescriptionFileName(),
				editLogForm.getDescriptionContent(),
				editLogForm.getShortDescription(), 
				editLogForm.getListModules().getSelectedValue(), 
				editLogForm.getListLogTypes().getSelectedValue(), 
				editLogForm.getListCustomers().getSelectedValue(), 
				userProducer.getLoggedUser() , 
				editLogForm.getListAssigTo().getSelectedValue(),
				appSession.getClientDateTime().toDate());
		
		return newLog;
	}

}
