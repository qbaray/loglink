package com.loglinkJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=LogType.TABLE)
@NamedQueries({@NamedQuery(name=LogType.QUERY_FIND_ALL, query="SELECT t FROM LogType t "
		+ "WHERE t.user = :user "
		+ "AND (t.isInactive IS NULL OR t.isInactive = 'N') "
		+ "ORDER BY t.logType")})
public class LogType extends ModelAbstract<LogType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="log_types";
	
	public static final String QUERY_FIND_ALL = "LogType.findAll";
	
	public static final String PARAM_USER = "user";
	
	@Column(name = "log_type", length=30, nullable=false)
	/*//@AuditableField(columnAlias="Log Type")*/
	private String logType;
	
	@ManyToOne
	@JoinColumn(name = "user_id")	
	private User user;

	@Column(name = "is_inactive", length=1, columnDefinition="CHAR")
	private String isInactive;
	
	public String getLogType() {
		return logType;
	}

	public void setLogType(String logType) {
		this.logType = logType;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	public boolean IsInactive() {
		return isInactive!=null && isInactive.equals("Y");
	}

	public void setIsInactive(boolean bIsInactive) {
		this.isInactive = bIsInactive?"Y":"N";
	}
}
