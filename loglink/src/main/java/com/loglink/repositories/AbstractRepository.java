package com.loglink.repositories;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.sql.DataSource;

import org.apache.commons.lang3.ObjectUtils;

import com.common.audit.AuditField;
import com.common.audit.AuditHandler;
import com.common.audit.annotations.Mapped;
import com.common.audit.enums.AuditTransactionType;
import com.common.service.UtilService;
import com.loglink.annotations.AppDataSource;
import com.loglink.producers.UserProducer;
import com.loglinkJpa.model.jpa.AuditInsert;
import com.loglinkJpa.model.jpa.AuditMaster;
import com.loglinkJpa.model.jpa.SequenceId;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

/**
 * Class to handle common tasks such as save, update, delete
 * @author Rainier Diaz
 *
 * @param <T>
 * @param <U>
 */
@Stateless
public class AbstractRepository<T, U> {

	@Inject
	protected EntityManager entityManager;
	
	@Inject
	private AuditHandler auditHandler;
	
	@Inject
	@AppDataSource
	private DataSource datasource;	
	
	@Inject
	private UserProducer userProducer;
	
	/**
	 * Get a lost of results
	 * @param query
	 * @return
	 * @throws Exception 
	 */
	
	@SuppressWarnings("unchecked")
	protected List<T> getResultList(Query query) throws Exception{
		List<T> resultList = query.getResultList();
		
		for(T element: resultList){
			((ModelAbstract<T>)element).prepareOriginal();
		}
		
		return resultList;
	}
	
	/**
	 * Get a single result and prepares its original
	 * @param query
	 * @return
	 * @throws Exception 
	 */
	@SuppressWarnings("unchecked")
	protected T getSingleResult(Query query) throws Exception{
		T element = null;
		
		try{
			element = (T) query.getSingleResult();
			((ModelAbstract<T>)element).prepareOriginal();
		}catch(Exception e){
			if(!(e instanceof NoResultException)){
				throw new Exception(e.getMessage());
			}
		}
		
		return element;
	}	
	
	/**
	 * Generate an ID for the specified table
	 * @param tableName
	 * @return
	 * @throws Exception
	 */
	protected String generateEntityId(String tableName) throws Exception{
		Integer entityId = null;		
		
		TypedQuery<SequenceId> query = entityManager.createNamedQuery(SequenceId.QUERY_FIND_BY_TAG_NAME, SequenceId.class);
		query.setParameter(SequenceId.PARAM_TAG_NAME, tableName);
		
		SequenceId sequenceId_Jpa = (SequenceId) getSingleResult(query);
		
		if(sequenceId_Jpa!=null){
			SequenceId seq2 = sequenceId_Jpa.createCopy();
			seq2.setNumPart(seq2.getNumPart() + 1);
			entityManager.merge(seq2);
			entityId = seq2.getNumPart();
		}else{
			entityId = 1;
			SequenceId sequenceId = new SequenceId();			
			sequenceId.setId(tableName);
			sequenceId.setChar1("A");
			sequenceId.setChar2("A");
			sequenceId.setNumPart(entityId);
			entityManager.persist(sequenceId);
		}				
		
		return entityId.toString();
	}
	
	/**
	 * Generate an Id for an Entity
	 * @param entityClass
	 * @return
	 * @throws Exception 
	 */
	protected String generateEntityId(Class<?> entityClass) throws Exception{		
		UtilService utilService = new UtilService();
		String tableName=utilService.getTableNameFromEntityClass(entityClass);		
		
		return generateEntityId(tableName);		
	}
	
	/**
	 * Generic method which implements actual data insertion
	 * It cascades up to all super classes
	 * @param element
	 * @throws Exception
	 */		
	public void save(T element) throws Exception{
		save(element, true);
	}
	
	@SuppressWarnings("unchecked")
	public void save(T element, boolean saveAudit) throws Exception{
		if(((ModelAbstract<T>) element).getId()==null || ((ModelAbstract<T>) element).getId().isEmpty()){
			((ModelAbstract<T>) element).setId(generateEntityId(element.getClass()));			
		}							
		
		entityManager.persist(element);	
		entityManager.flush();
		
		if(saveAudit){
			saveAuditInsert(element);
		}
	}
	
	/**
	 * save audit update
	 * @throws Exception 
	 */
	@SuppressWarnings("unchecked")
	private void saveAuditUpdate(T element) throws Exception{
		List<AuditField> listAuditField = auditHandler.prepareAuditUpdate(element.getClass(), 
				((ModelAbstract<T>) element).getId(), 
				userProducer.getLoggedUser().getFullName());
		UtilService utilService = new UtilService();
		for(AuditField field: listAuditField){
			Object oldValue = utilService.getPropertyValue(((ModelAbstract<T>) element).getOriginalCopy(), field.getFieldName());
			Object newValue = utilService.getPropertyValue(element, field.getFieldName());
			
			if(ObjectUtils.notEqual(oldValue, newValue)){
				if(!field.getAuditableField().joinColumn().isEmpty()){
					
					if(oldValue!=null){						
						oldValue = utilService.getPropertyValue(oldValue, field.getAuditableField().joinColumn());
					}
					
					if(newValue!=null){
						newValue = utilService.getPropertyValue(newValue, field.getAuditableField().joinColumn());
					}
				  	
				}
				
				if(field.getAuditableField().mappedValues().length>0){
					for(Mapped mapped: field.getAuditableField().mappedValues()){
						if(oldValue!=null && Objects.equals(oldValue.toString(), mapped.key())){
							oldValue = mapped.value();
						}
						
						if(newValue!=null && Objects.equals(newValue.toString(), mapped.key())){
							newValue = mapped.value();
						}
					}
				}
				
				if(field.getAuditableField().protectedField()){
					oldValue = "****";
					newValue = "******";
				}
				
				AuditMaster audit = new AuditMaster();
				audit.setFieldId(field.getFieldId());
				audit.setModifiedBy(field.getUserName());
				audit.setTableName(field.getTableName());
				audit.setFieldName(field.getAuditableField().columnAlias().isEmpty()?field.getFieldName():field.getAuditableField().columnAlias());
				audit.setOldValue(oldValue!=null?oldValue.toString():null);
				audit.setNewValue(newValue!=null?newValue.toString():null);
				audit.setTransactionType(AuditTransactionType.U);
								
				audit.setId(generateEntityId(AuditMaster.class));
				entityManager.persist(audit);	
				entityManager.flush();
			}						
		}
	}
	
	/**
	 * Save audit insert
	 * @param auditField
	 * @throws Exception 
	 */	
	@SuppressWarnings("unchecked")
	protected void saveAuditInsert(T element) throws Exception{		
		AuditField auditField = auditHandler.prepareAuditInsert(element.getClass(), 
				((ModelAbstract<T>) element).getId(), 
				userProducer.getLoggedUser().getFullName());
				
		if(auditField!=null){
			AuditInsert auditInsert = new AuditInsert();
			auditInsert.setRecordId(auditField.getFieldId());
			auditInsert.setInsertedBy(auditField.getUserName());
			auditInsert.setTableName(auditField.getTableName());
			
			auditInsert.setId(generateEntityId(AuditInsert.class));
			entityManager.persist(auditInsert);	
			entityManager.flush();
		}
	}
	
	/**
	 * Generic method to perform Updates
	 * @param oldElement
	 * @param newElement
	 * @throws Exception
	 */
	public void update(T newElement) throws Exception{
		entityManager.merge(newElement);
		entityManager.flush();
		
		saveAuditUpdate(newElement);
	}	
			
	
	/**
	 * Delete an Element
	 * @param element
	 * @throws Exception
	 */	
	public void remove(T element) throws Exception{		
		UtilService utilService = new UtilService();
		T toRemove = (T) entityManager.getReference(utilService.getParametrizedClassType(this.getClass(), 0), getEntityId(element));			
		entityManager.remove(toRemove);	
		entityManager.flush();
	}
	
	@SuppressWarnings("unchecked")
	public U getEntityId(T entity) {		
		return (U) entityManager.getEntityManagerFactory().getPersistenceUnitUtil().getIdentifier(entity);
	}
	
	/**
	 * Generic method find by ID
	 * @return
	 * @throws Exception 
	 */	
	@SuppressWarnings("unchecked")
	public T findById(U id) throws Exception{
		UtilService utilService = new UtilService();
		Class<T> clazz = (Class<T>) utilService.getParametrizedClassType(this.getClass(), 0);
		
		return findById(id, clazz);
	}
	
	@SuppressWarnings("unchecked")
	public T findById(U id, Class<?> clazz) throws Exception{			
		
		T obj = (T) entityManager.find(clazz, id);
		((ModelAbstract<T>)obj).prepareOriginal();
		
		return obj;
	}
	
	/**
	 * Prepare for stored procedure call
	 * @param procedureName
	 * @param paramsCount
	 * @return
	 * @throws SQLException
	 */
	protected CallableStatement prepareCall(String procedureName, int paramsCount) throws SQLException{
    	CallableStatement cstm = null;
    	
    	String preparedProc = "{call " + procedureName + "(";
    	
    	for(int i=0;i<paramsCount;i++){
    		preparedProc += "?";
    		if(i<paramsCount-1){
    			preparedProc += ",";
    		}
    	}
    	preparedProc += ")}";
    	
    	cstm = datasource.getConnection().prepareCall(preparedProc);
    	
    	return cstm;
    }
}
