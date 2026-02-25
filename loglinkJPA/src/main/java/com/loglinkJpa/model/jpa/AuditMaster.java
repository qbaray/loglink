package com.loglinkJpa.model.jpa;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import com.common.audit.enums.AuditTransactionType;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=AuditMaster.TABLE)
@NamedQueries({@NamedQuery(name=AuditMaster.QUERY_FIND_BY_TABLE_RECORD_ID, query="SELECT a FROM AuditMaster a WHERE a.tableName = :tableName AND a.fieldId = :fieldId ORDER BY a.dateTime DESC")})
public class AuditMaster extends ModelAbstract<AuditMaster> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="audit_master";
	
	public static final String QUERY_FIND_BY_TABLE_RECORD_ID = "AuditMaster.queryFindByTableRecordId";
	
	public static final String PARAM_TABLE_NAME= "tableName"; 
	public static final String PARAM_FIELD_ID= "fieldId";

	@Override
	protected void initialize() {
		this.dateTime = new Date();
	}
	
	@Column(name = "table_name", length=30, nullable=false)
	private String tableName;
	
	@Column(name = "field_id", length=30, nullable=false)
	private String fieldId;
	
	@Column(name = "field_name", length=30, nullable=false)
	private String fieldName;
	
	@Column(name = "old_value")
	private String oldValue;
	
	@Column(name = "new_value")
	private String newValue;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "date_time")
	private Date dateTime;
	
	@Column(name = "modified_by", length=30, nullable=false)
	private String modifiedBy;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "trans_type")
	private AuditTransactionType transactionType;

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

	/**
	 * @return the fieldId
	 */
	public String getFieldId() {
		return fieldId;
	}

	/**
	 * @param fieldId the fieldId to set
	 */
	public void setFieldId(String fieldId) {
		this.fieldId = fieldId;
	}

	/**
	 * @return the fieldName
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * @param fieldName the fieldName to set
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * @return the oldValue
	 */
	public String getOldValue() {
		return oldValue;
	}

	/**
	 * @param oldValue the oldValue to set
	 */
	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	/**
	 * @return the newValue
	 */
	public String getNewValue() {
		return newValue;
	}

	/**
	 * @param newValue the newValue to set
	 */
	public void setNewValue(String newValue) {
		this.newValue = newValue;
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
	 * @return the modifiedBy
	 */
	public String getModifiedBy() {
		return modifiedBy;
	}

	/**
	 * @param modifiedBy the modifiedBy to set
	 */
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	/**
	 * @return the transactionType
	 */
	public AuditTransactionType getTransactionType() {
		return transactionType;
	}

	/**
	 * @param transactionType the transactionType to set
	 */
	public void setTransactionType(AuditTransactionType transactionType) {
		this.transactionType = transactionType;
	}	
}
