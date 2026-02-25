package com.loglink.app.logs.worktime;

import java.util.List;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;

/**
 * Form class for Work Time Edition functionalities
 * @author Ray
 *
 */
@Named
@ViewScoped
public class EditWorkTimeForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * ID to the work log which is being edited
	 */
	private String editingWorkLogId;
	
	/**
	 * List of distinct reasons
	 */
	private  List<String> distinctReasons;
	
	/**
	 * The selected reason
	 */
	private String selectedReason;

	public List<String> getDistinctReasons() {
		return distinctReasons;
	}

	public void setDistinctReasons(List<String> distinctReasons) {
		this.distinctReasons = distinctReasons;
	}

	public String getSelectedReason() {
		return selectedReason;
	}

	public void setSelectedReason(String selectedReason) {
		this.selectedReason = selectedReason;
	}

	public String getEditingWorkLogId() {
		return editingWorkLogId;
	}

	public void setEditingWorkLogId(String editingWorkLogId) {
		this.editingWorkLogId = editingWorkLogId;
	}		

}
