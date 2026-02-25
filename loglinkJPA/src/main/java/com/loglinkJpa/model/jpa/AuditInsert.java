package com.loglinkJpa.model.jpa;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;
@Entity
@Table(name=AuditInsert.TABLE)

@NamedQueries({@NamedQuery(name=AuditInsert.QUERY_FIND_BY_TABLE_RECORD_ID, query="SELECT a FROM AuditInsert a WHERE a.tableName = :tableName AND a.recordId = :recordId")})
public class AuditInsert extends ModelAbstract<AuditInsert>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="audit_insert";
	
	public static final String QUERY_FIND_BY_TABLE_RECORD_ID = "AuditInsert.queryFindByTableRecordId";
	
	public static final String PARAM_TABLE_NAME= "tableName"; 
	public static final String PARAM_RECORD_ID= "recordId";
	
	@Override
	protected void initialize() {
		this.dateTime = new Date();
	}
	
	@Column(name = "record_id", length=30, nullable=false)
	private String recordId;
	
	@Column(name = "inserted_by", length=90, nullable=false)
	private String insertedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "date_time")
	private Date dateTime;
	
	@Column(name = "table_name", length=30, nullable=false)
	private String tableName;

	/**
	 * @return the recordId
	 */
	public String getRecordId() {
		return recordId;
	}

	/**
	 * @param recordId the recordId to set
	 */
	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}

	/**
	 * @return the insertedBy
	 */
	public String getInsertedBy() {
		return insertedBy;
	}

	/**
	 * @param insertedBy the insertedBy to set
	 */
	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	/**
	 * @return the dateTime
	 */
	public Date getDateTime() {
		return dateTime;
	}

	/**
	 * @param dateTime the dateTime to set
	 */
	public void setDateTime(Date dateTime) {
		this.dateTime = dateTime;
	}

	/**
	 * @return the tableName
	 */
	public String getTableName() {
		return tableName;
	}

	/**
	 * @param tableName the tableName to set
	 */
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
}
