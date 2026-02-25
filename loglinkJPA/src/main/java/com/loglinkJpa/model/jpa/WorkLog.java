package com.loglinkJpa.model.jpa;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=WorkLog.TABLE)
@NamedQueries({@NamedQuery(name=WorkLog.QUERY_FIND_ALL_OPEN, query="SELECT w FROM WorkLog w "
															     + "WHERE w.log = :log "
															     + "AND w.closed = 'N' "
															     + "AND w.stopTime IS NOT NULL "
															     + "ORDER BY w.startTime, w.stopTime"),
	@NamedQuery(name=WorkLog.QUERY_FIND_ALL_CLOSED, query="SELECT w FROM WorkLog w "
		     + "WHERE w.log = :log "
		     + "AND w.closed = 'Y' AND w.stopTime IS NOT NULL ORDER BY w.startTime, w.stopTime"),
	@NamedQuery(name=WorkLog.QUERY_FIND_ALL, query="SELECT w FROM WorkLog w WHERE w.log = :log AND w.stopTime IS NOT NULL ORDER BY w.startTime, w.stopTime"),
	@NamedQuery(name=WorkLog.QUERY_FIND_WORKING, query="SELECT w FROM WorkLog w JOIN FETCH w.log l "
			+ "WHERE l.user = :user "
			+ "AND w.stopTime IS NULL"),
	@NamedQuery(name=WorkLog.QUERY_FIND_WORKING_FOR_LOG, query="SELECT w FROM WorkLog w "
			+ "WHERE w.log = :log "
			+ "AND w.stopTime IS NULL"),
	@NamedQuery(name=WorkLog.QUERY_FIND_WORKING_FOR_REASON, query="SELECT w FROM WorkLog w "
			+ "WHERE w.log = :log "
			+ "AND w.stopTime IS NOT NULL "
			+ "ORDER BY w.startTime DESC"),
	@NamedQuery(name=WorkLog.QUERY_FIND_DISTINCT_REASON, query="SELECT DISTINCT w.workReason "
			+ "FROM WorkLog w "
			+ "WHERE w.log = :log "			
			+ "ORDER BY w.workReason"),
	@NamedQuery(name=WorkLog.QUERY_FIND_ALL_OPEN_FOR_DATE, query="SELECT w FROM WorkLog w "
		     + "WHERE w.log = :log "
		     + "AND w.closed = 'N' "
		     + "AND w.stopTime IS NOT NULL "
		     + "AND FUNC('DATE',w.startTime) = :startDate "
		     + "ORDER BY w.startTime, w.stopTime")})
public class WorkLog extends ModelAbstract<WorkLog> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="work_log";
	
	public static final String QUERY_FIND_ALL_OPEN = "WorkLog.findAllOpen";
	public static final String QUERY_FIND_ALL_CLOSED = "WorkLog.findAllClosed";
	public static final String QUERY_FIND_ALL = "WorkLog.findAll";
	public static final String QUERY_FIND_WORKING = "WorkLog.findWorking";
	public static final String QUERY_FIND_WORKING_FOR_LOG = "WorkLog.findWorkingForLog";
	public static final String QUERY_FIND_WORKING_FOR_REASON = "WorkLog.findWorkingForReason";
	public static final String QUERY_FIND_DISTINCT_REASON = "WorkLog.findDistinctReason";
	public static final String QUERY_FIND_ALL_OPEN_FOR_DATE = "WorkLog.findAllOpenFor Date";
	
	public static final String PARAM_LOG = "log";
	public static final String PARAM_USER = "user";
	public static final String PARAM_START_DATE = "startDate";
	
	@ManyToOne
	@JoinColumn(name = "log_id")
	private Log log;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "start_time")	
	private Date startTime;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "stop_time")	
	private Date stopTime;
	
	@Column(name = "closed", length=1, columnDefinition="CHAR")
	private String closed;

	@Column(name = "work_reason")
	private String workReason;
	
	/**
	 * Create a new instance of {@link WorkLog}
	 * @return
	 */
	public static WorkLog createInstance(Log log){
		WorkLog newWorkLog = new WorkLog();
		
		newWorkLog.setLog(log);
		newWorkLog.setClosed(false);
		newWorkLog.setWorkReason(log.getShortDescription());
		
		return newWorkLog;
	}
	
	public Log getLog() {
		return log;
	}

	public void setLog(Log log) {
		this.log = log;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getStopTime() {
		return stopTime;
	}

	public void setStopTime(Date stopTime) {
		this.stopTime = stopTime;
	}

	public boolean isClosed() {
		return closed!=null && closed.equals("Y");
	}

	public void setClosed(boolean isClosed) {
		this.closed = isClosed?"Y":"N";
	}

	public String getWorkReason() {
		return workReason;
	}

	public void setWorkReason(String workReason) {
		this.workReason = workReason;
	}				
}
