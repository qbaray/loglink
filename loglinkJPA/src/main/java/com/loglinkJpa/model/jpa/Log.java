package com.loglinkJpa.model.jpa;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.loglinkJpa.model.enums.LogStatus;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=Log.TABLE)
@NamedQueries({@NamedQuery(name=Log.QUERY_FIND_ALL_FOR_PARENT_LIST, 
			   query="SELECT l FROM Log l "
			   		+ "JOIN FETCH l.module "
			   		+ "JOIN FETCH l.logType "
			   		+ "JOIN FETCH l.customer "			   					   		
			   		+ "WHERE l.user = :user "	
			   		+ "AND l != :currentLog "
			   		+ "AND l NOT IN (SELECT l2 FROM Log l2 "				   		
				   		+ "WHERE l2.parentLog = :currentLog)"
			   		+ "ORDER BY l.creationDateTime DESC"),
	@NamedQuery(name=Log.QUERY_FIND_PARENT, 
	   query="SELECT l FROM Log l "
	   		+ "JOIN FETCH l.module "
	   		+ "JOIN FETCH l.logType "
	   		+ "JOIN FETCH l.customer "
	   		+ "JOIN FETCH l.assignedBy "
	   		+ "JOIN FETCH l.parentLog "
	   		+ "WHERE l = :currentLog"),
	@NamedQuery(name=Log.QUERY_FIND_CHILDREN, 
	   query="SELECT l FROM Log l "
	   		+ "JOIN FETCH l.module "
	   		+ "JOIN FETCH l.logType "
	   		+ "JOIN FETCH l.customer "
	   		+ "JOIN FETCH l.assignedBy "
	   		+ "JOIN FETCH l.parentLog "
	   		+ "WHERE l.parentLog = :parentLog"),
	@NamedQuery(name=Log.QUERY_FIND_ALL_LOGS,
	   query="SELECT l FROM Log l"),
	@NamedQuery(name=Log.QUERY_FIND_ALL_BY_STATUS_FOR_COUNT,
	   query="SELECT l FROM Log l "
	   		+ "JOIN FETCH l.module "
	   		+ "JOIN FETCH l.logType "
	   		+ "JOIN FETCH l.customer "
	   		+ "WHERE l.status = :status "
	   		+ "AND l.user = :user"),
	@NamedQuery(name=Log.QUERY_FIND_ALL_LOGS_BY_USER,
	   query="SELECT l FROM Log l "
	   		+ "JOIN FETCH l.module "
	   		+ "JOIN FETCH l.logType "
	   		+ "JOIN FETCH l.customer "
	   		+ "WHERE l.user = :user "
	   		+ "ORDER BY l.creationDateTime DESC")})
public class Log extends ModelAbstract<Log>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="logs";
	
	public static final String QUERY_FIND_ALL_FOR_PARENT_LIST ="Log.queryFindAllForParentList";	
	public static final String QUERY_FIND_PARENT ="Log.queryFindParent";
	public static final String QUERY_FIND_CHILDREN ="Log.queryFindChildren";
	public static final String QUERY_FIND_ALL_LOGS ="Log.queryFindAllLogs";
	public static final String QUERY_FIND_ALL_BY_STATUS_FOR_COUNT ="Log.queryFindAllByStatusForCount";
	public static final String QUERY_FIND_ALL_LOGS_BY_USER ="Log.queryFindAllLogsByUser";
	
	
	public static final String PARAM_USER = "user";
	public static final String PARAM_CURRENT_LOG = "currentLog";
	public static final String PARAM_PARENT_LOG = "parentLog";
	public static final String PARAM_STATUS = "status";
	
	@Column(name = "log_number", length=199, nullable=false)
	/*//@AuditableField(columnAlias="Short Description")*/
	private String shortDescription;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "log_status", length=20, nullable=false)
	/*//@AuditableField(columnAlias="Status")*/
	private LogStatus status;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "log_datetime")	
	private Date creationDateTime;
	
	@Column(name = "log_description")
	/*//@AuditableField(columnAlias="Description", htmlFormattedField=true)*/
	private String descriptionFileName;
	
	@ManyToOne
	@JoinColumn(name = "log_module")	
	/*//@AuditableField(columnAlias="Module", 					
	joinColumn="id")*/
	private Module module;
	
	@ManyToOne
	@JoinColumn(name = "log_type")	
	/*//@AuditableField(columnAlias="Log Type", 					
	joinColumn="id")*/
	private LogType logType;

	@ManyToOne
	@JoinColumn(name = "user_id")	
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "customer_id")	
	/*//@AuditableField(columnAlias="Customer", 					
	joinColumn="id")*/
	private Customer customer;
	
	@Column(name = "isdeleted", length=1, columnDefinition="CHAR")
	/*//@AuditableField(columnAlias="Deleted", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
	@Mapped(key = "false", value = "No")})*/
	private String deleted;
	
	@ManyToOne
	@JoinColumn(name = "assigned_by")	
	private User assignedBy;
	
	@Column(name = "ref_number", length=30, nullable=false)
	private String refNumber;
	
	@Column(name = "working", length=1, columnDefinition="CHAR")	
	private String working;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "closed_datetime")	
	////@AuditableField(columnAlias="Closed Date")
	private Date closeDateTime;
		
	@ManyToOne
	@JoinColumn(name = "parent_log")	
	////@AuditableField(columnAlias="Parent Log", joinColumn="id")
	private Log parentLog;
	
	@Transient
	private transient List<Log> childrenLogs;
	
	@Transient
	private transient String openTimeHHMMSS;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "last_modified")	
	private Date lastModified;
	
	/**
	 * Content of log description if saved file
	 */
	@Transient
	private transient String descriptionContent;
	
	/**
	 * Create a new Log instance
	 * @return
	 */
	public static Log createInstance(String refNumber, String descriptionFileName, String descriptionContent, String shortDescription,
			Module module, LogType logType, Customer customer, User assignedBy, User user, Date date){
		
		Log log = new Log();
		
		log.setRefNumber(refNumber);
		log.setStatus(LogStatus.OPEN);
		log.setCreationDateTime(date);
		log.setDescriptionFileName(descriptionFileName);
		log.setDescriptionContent(descriptionContent);
		log.setShortDescription(shortDescription);
		log.setModule(module);
		log.setLogType(logType);
		log.setCustomer(customer);
		log.setUser(user);
		log.setParentLog(null);
		log.setWorking(false);
		log.setCloseDateTime(null);
		log.setAssignedBy(assignedBy);
		
		return log;
	}
	
	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}
	
	public LogStatus getStatus() {
		return status;
	}

	public void setStatus(LogStatus status) {
		this.status = status;
	}

	public Date getCreationDateTime() {
		return creationDateTime;
	}

	public void setCreationDateTime(Date creationDateTime) {
		this.creationDateTime = creationDateTime;
	}	
	
	public String getDescriptionFileName() {
		return descriptionFileName;
	}

	public void setDescriptionFileName(String descriptionFileName) {
		this.descriptionFileName = descriptionFileName;
	}

	public Module getModule() {
		return module;
	}

	public void setModule(Module module) {
		this.module = module;
	}

	public LogType getLogType() {
		return logType;
	}

	public void setLogType(LogType logType) {
		this.logType = logType;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public boolean isDeleted() {
		return deleted != null && deleted.equals("Y");
	}

	public void setDeleted(boolean isDeleted) {
		this.deleted = isDeleted?"Y":"N";
	}

	public User getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(User assignedBy) {
		this.assignedBy = assignedBy;
	}

	public String getRefNumber() {
		return refNumber;
	}

	public void setRefNumber(String refNumber) {
		this.refNumber = refNumber;
	}

	public boolean isWorking() {
		return working!=null && working.equals("Y");
	}

	public void setWorking(boolean isWorking) {
		this.working = isWorking?"Y":"N";
	}

	public Date getCloseDateTime() {
		return closeDateTime;
	}

	public void setCloseDateTime(Date closeDateTime) {
		this.closeDateTime = closeDateTime;
	}

	public Log getParentLog() {
		return parentLog;
	}

	public void setParentLog(Log parentLog) {
		this.parentLog = parentLog;
	}

	public List<Log> getChildrenLogs() {
		return childrenLogs;
	}

	public void setChildrenLogs(List<Log> childrenLogs) {
		this.childrenLogs = childrenLogs;
	}

	public String getOpenTimeHHMMSS() {
		return openTimeHHMMSS;
	}

	public void setOpenTimeHHMMSS(String openTimeHHMMSS) {
		this.openTimeHHMMSS = openTimeHHMMSS;
	}

	public Date getLastModified() {
		return lastModified;
	}

	public void setLastModified(Date lastModified) {
		this.lastModified = lastModified;
	}

	public String getDescriptionContent() {
		return descriptionContent;
	}

	public void setDescriptionContent(String descriptionContent) {
		this.descriptionContent = descriptionContent;
	}		
}
