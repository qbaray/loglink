package com.loglink.app.beans;

import java.util.Date;

/**
 * Value object for Work Time detail
 * @author rdiaz
 *
 */
public class WorkTimeDetailBean {

	public WorkTimeDetailBean(String id, Date fromTime, Date toTime, Long milliseconds, String workreason, boolean closed){
		this.id = id;
		this.fromTime = fromTime;
		this.toTime = toTime;
		this.milliseconds = milliseconds;		
		this.workReason = workreason;
		this.closed = closed;
	}
	
	private String id;
	
	/**
	 * Flag to determine whether this work time has been closed
	 */
	private boolean closed;
	
	/**
	 * Work Reason
	 */
	private String workReason;
	
	/**
	 * Milliseconds between start and end time
	 */
	private Long milliseconds;
	
	/**
	 * From Time
	 */
	private Date fromTime;
	
	/**
	 * To Time
	 */
	private Date toTime;
	
	/**
	 * HH:MM
	 */
	private String timeWorked;

	public Date getFromTime() {
		return fromTime;
	}

	public void setFromTime(Date fromTime) {
		this.fromTime = fromTime;
	}

	public Date getToTime() {
		return toTime;
	}

	public void setToTime(Date toTime) {
		this.toTime = toTime;
	}

	public String getTimeWorked() {
		return timeWorked;
	}

	public void setTimeWorked(String timeWorked) {
		this.timeWorked = timeWorked;
	}

	public Long getMilliseconds() {
		return milliseconds;
	}

	public void setMilliseconds(Long milliseconds) {
		this.milliseconds = milliseconds;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getWorkReason() {
		return workReason;
	}

	public void setWorkReason(String workReason) {
		this.workReason = workReason;
	}

	public boolean isClosed() {
		return closed;
	}

	public void setClosed(boolean closed) {
		this.closed = closed;
	}					
}
