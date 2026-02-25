package com.loglink.app.beans;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Value object for work time list
 * @author rdiaz
 *
 */
public class WorkTimeBean {
	
	public WorkTimeBean(Date date, Long milliseconds){
		this.date = date;
		this.milliseconds = milliseconds;
		this.listDetail = new ArrayList<>();
		this.hasOpenTime = true;
	}
	
	/**
	 * Flag to determine whether this Work Time has any sub work time which is open
	 */
	private boolean hasOpenTime;
	
	/**
	 * Milliseconds between start and end time
	 */
	private Long milliseconds;
	
	/**
	 * The working date
	 */
	private Date date;
	
	/**
	 * How much time worked (HH:MM)
	 */
	private String timeWorked;
	
	/**
	 * List of detail
	 */
	private List<WorkTimeDetailBean> listDetail;

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getTimeWorked() {
		return timeWorked;
	}

	public void setTimeWorked(String timeWorked) {
		this.timeWorked = timeWorked;
	}

	public List<WorkTimeDetailBean> getListDetail() {
		return listDetail;
	}

	public void setListDetail(List<WorkTimeDetailBean> listDetail) {
		this.listDetail = listDetail;
	}

	public Long getMilliseconds() {
		return milliseconds;
	}

	public void setMilliseconds(Long milliseconds) {
		this.milliseconds = milliseconds;
	}

	public boolean isHasOpenTime() {
		return hasOpenTime;
	}

	public void setHasOpenTime(boolean hasOpenTime) {
		this.hasOpenTime = hasOpenTime;
	}	
}
