package com.loglink.app.logs.logdetail;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.TabChangeEvent;

import com.loglink.app.logs.LogForm;
import com.loglink.app.logs.logattachments.LogAttachmentDataTable;
import com.loglink.app.logs.lognotes.LogNotesDataTable;
import com.loglink.app.logs.logobjects.LogObjectsDataTable;
import com.loglink.app.logs.worktime.WorkTimeController;
import com.loglink.app.logs.worktime.WorkTimeForm;
import com.loglink.enums.WorkTimeOption;
import com.loglink.repositories.LogAttachmentRepository;
import com.loglink.repositories.LogNoteRepository;
import com.loglink.repositories.LogObjectRepository;
import com.loglink.services.MessageService;

/**
 * Controller class for Log Detail functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class LogDetailController{

	@Inject
	private LogObjectsDataTable logObjectsDataTable;
	
	@Inject
	private LogObjectRepository logObjectRepository;
	
	@Inject
	private LogDetailForm logDetailForm;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private LogNotesDataTable logNotesDataTable;
	
	@Inject
	private LogNoteRepository logNoteRepository;
	
	@Inject
	private LogAttachmentDataTable logAttachmentDataTable;
	
	@Inject
	private LogAttachmentRepository logAttachmentRepository;
	
	@Inject
	private MessageService messageService;
		
	@Inject
	private WorkTimeForm workTimeForm;
		
	@Inject
	private WorkTimeController workTimeController;
	
	/**
	 * Invoked when tabs change
	 * @param event
	 */
	public void onTabChange(TabChangeEvent event) {
		try{
			if(event.getTab()!=null){
				if(event.getTab().getId().equals("tabObjects")){
					if(!logDetailForm.isObjectsLoaded()){
						logObjectsDataTable.setValues(logObjectRepository.findAll(logForm.getSelectedLog()));
						//logDetailForm.setObjectsLoaded(true);
					}
				}else if(event.getTab().getId().equals("tabNotes")){
					if(!logDetailForm.isNotesLoaded()){
						logNotesDataTable.setValues(logNoteRepository.findAll(logForm.getSelectedLog()));
						//logDetailForm.setObjectsLoaded(true);
					}
				}else if(event.getTab().getId().equals("tabattachments")){
					if(!logDetailForm.isAttachmentsLoaded()){		
						try{
							logAttachmentDataTable.setValues(logAttachmentRepository.findAll());
							//logDetailForm.setAttachmentsLoaded(true);
						}catch(Exception e){
							messageService.addErrorMessage(e);
						}
					}
				}else if(event.getTab().getId().equals("tabworktime")){
					if(!logDetailForm.isWorkTimeLoaded()){
						workTimeForm.setSelectedWorkTimeOption(WorkTimeOption.CURRENT);
						workTimeController.refresh();
						//logDetailForm.setWorkTimeLoaded(true);
					}
				}
			}
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
}
