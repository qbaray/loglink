package com.loglink.app.logs.lognotes;

import java.text.ParseException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.logs.LogForm;
import com.loglink.interfaces.TransactionalController;
import com.loglink.repositories.LogNoteRepository;
import com.loglink.services.MessageService;
import com.loglink.services.RequestService;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.jpa.LogNote;

/**
 * Controller class for Note class functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class EditNoteController implements TransactionalController<LogNote> {

	@Inject
	private EditNoteForm editNoteForm;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private LogNoteRepository logNoteRepository;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private RequestService requestService;
	
	@Inject
	private LogNotesDataTable logNotesDataTable;
	
	@Inject
	private AppSession appSession;
		
	@Override
	public void save() {	
		if(editNoteForm.getEditIndex()>=0){
			update();
		}else{						
			try{
				LogNote logNote = createModelObject();
				
				logNoteRepository.save(logNote);				
				logNotesDataTable.setValues(logNoteRepository.findAll(logForm.getSelectedLog()));
				requestService.sendParamOk(true);
			}catch(Exception e){
				messageService.addDlgErrorMessage(e);
				requestService.sendParamOk(false);
			}
		}
	}

	@Override
	public LogNote createModelObject() throws ParseException {		
		LogNote logNote = LogNote.createInstance(logForm.getSelectedLog(), editNoteForm.getNoteFileName(), editNoteForm.getNoteContent(), appSession.getClientDateTime().toDate());	
		
		return logNote;
	}
	
	/**
	 * On New Note event
	 */
	public void onNewNote(){		
		editNoteForm.setNoteFileName("");
		editNoteForm.setNoteContent("");
		editNoteForm.setEditIndex(-1);
	}
	
	/**
	 * On editing an note
	 */
	public void onEditNote(int index){		
		editNoteForm.setNoteContent(logNotesDataTable.getValues().get(index).getNoteContent());
		editNoteForm.setEditIndex(index);
	}
	
	/**
	 * On delete an note
	 * @param index
	 */
	public void onDeleteNote(int index){
		try{
			LogNote logNote = logNotesDataTable.getValues().get(index);
			logNoteRepository.remove(logNote);
			logNotesDataTable.setValues(logNoteRepository.findAll(logForm.getSelectedLog()));
			requestService.sendParamOk(true);
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
			requestService.sendParamOk(false);
		}		
	}
	
	/**
	 * Update editing note
	 */
	private void update(){
		LogNote logNote = logNotesDataTable.getValues().get(editNoteForm.getEditIndex());
		logNote.setNoteContent(editNoteForm.getNoteContent());
		try{
			logNoteRepository.update(logNote);			
			logNotesDataTable.setValues(logNoteRepository.findAll(logForm.getSelectedLog()));
			requestService.sendParamOk(true);
		}catch(Exception e){
			messageService.addDlgErrorMessage(e);
			requestService.sendParamOk(false);
		}
	}

}
