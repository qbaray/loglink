package com.loglink.app.logs.logobjects;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.logs.LogForm;
import com.loglink.interfaces.TransactionalController;
import com.loglink.repositories.LogObjectRepository;
import com.loglink.services.MessageService;
import com.loglink.services.RequestService;
import com.loglinkJpa.model.jpa.LogObject;

/**
 * Controller class for Object class functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class EditObjectController implements TransactionalController<LogObject> {

	@Inject
	private EditObjectForm editObjectForm;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private LogObjectRepository logObjectRepository;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private RequestService requestService;
	
	@Inject
	private LogObjectsDataTable logObjectsDataTable;	
	
	@Override
	public void save() {
		if(editObjectForm.getEditIndex()>=0){
			update();
		}else{
			LogObject logObject = createModelObject();
			
			try{
				logObjectRepository.save(logObject);
				logObjectsDataTable.setValues(logObjectRepository.findAll(logForm.getSelectedLog()));
				requestService.sendParamOk(true);
			}catch(Exception e){
				messageService.addDlgErrorMessage(e);
				requestService.sendParamOk(false);
			}
		}
	}

	@Override
	public LogObject createModelObject() {		
		LogObject logObject = LogObject.createInstance(logForm.getSelectedLog(), editObjectForm.getObjectName(), editObjectForm.getObjectNotes());		
		
		return logObject;
	}

	/**
	 * On New Object event
	 */
	public void onNewObject(){
		editObjectForm.setObjectName("");
		editObjectForm.setObjectNotes("");
		editObjectForm.setEditIndex(-1);
	}
	
	/**
	 * On editing an object
	 */
	public void onEditObject(int index){
		editObjectForm.setObjectName(logObjectsDataTable.getValues().get(index).getName());
		editObjectForm.setObjectNotes(logObjectsDataTable.getValues().get(index).getNotes());
		editObjectForm.setEditIndex(index);
	}
	
	/**
	 * On delete an object
	 * @param index
	 */
	public void onDeleteObject(int index){
		try{
			LogObject logObject = logObjectsDataTable.getValues().get(index);
			logObjectRepository.remove(logObject);
			logObjectsDataTable.setValues(logObjectRepository.findAll(logForm.getSelectedLog()));
			requestService.sendParamOk(true);
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
			requestService.sendParamOk(false);
		}		
	}
	
	/**
	 * Update editing object
	 */
	private void update(){
		LogObject logObject = logObjectsDataTable.getValues().get(editObjectForm.getEditIndex());
		logObject.setName(editObjectForm.getObjectName());
		logObject.setNotes(editObjectForm.getObjectNotes());
		try{
			logObjectRepository.update(logObject);
			logObjectsDataTable.setValues(logObjectRepository.findAll(logForm.getSelectedLog()));
			requestService.sendParamOk(true);
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
			requestService.sendParamOk(false);
		}
	}
}
