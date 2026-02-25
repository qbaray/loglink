package com.loglink.app.logs.worktime;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;
import com.loglink.enums.WorkTimeOption;

/**
 * Form class for Work Time functionalities
 * @author Ray
 *
 */
@Named
@ViewScoped
public class WorkTimeForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Selected work time option
	 */
	private WorkTimeOption selectedWorkTimeOption;
	
	/**
	 * Total amount of hours
	 */
	private int totalHours;
		
	/**
	 * Total amount of minutes
	 */
	private int totalMinutes;
	
	/**
	 * Total amount of seconds
	 */
	private int totalSeconds;
	
	/**
	 * Sub total amount of hours for each time record
	 */
	private int partialHours;
	
	/**
	 * Sub total amount of minutes for each time record
	 */
	private int partialMinutes;
	
	/**
	 * Sub total amount of seconds for each time record
	 */
	private int partialSeconds;
	
	/**
	 * Total time worked (HH:MM)
	 */
	private String totalHHMMTime;

	public WorkTimeOption getSelectedWorkTimeOption() {
		return selectedWorkTimeOption;
	}

	public void setSelectedWorkTimeOption(WorkTimeOption selectedWorkTimeOption) {
		this.selectedWorkTimeOption = selectedWorkTimeOption;
	}

	public int getTotalHours() {
		return totalHours;
	}

	public void setTotalHours(int totalHours) {
		this.totalHours = totalHours;
	}

	public int getTotalMinutes() {
		return totalMinutes;
	}

	public void setTotalMinutes(int totalMinutes) {
		this.totalMinutes = totalMinutes;
	}

	public String getTotalHHMMTime() {
		return totalHHMMTime;
	}

	public void setTotalHHMMTime(String totalHHMMTime) {
		this.totalHHMMTime = totalHHMMTime;
	}

	public int getPartialHours() {
		return partialHours;
	}

	public void setPartialHours(int partialHours) {
		this.partialHours = partialHours;
	}

	public int getPartialMinutes() {
		return partialMinutes;
	}

	public void setPartialMinutes(int partialMinutes) {
		this.partialMinutes = partialMinutes;
	}

	public int getPartialSeconds() {
		return partialSeconds;
	}

	public void setPartialSeconds(int partialSeconds) {
		this.partialSeconds = partialSeconds;
	}

	public int getTotalSeconds() {
		return totalSeconds;
	}

	public void setTotalSeconds(int totalSeconds) {
		this.totalSeconds = totalSeconds;
	}		
}
