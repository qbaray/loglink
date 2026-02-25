package com.loglinkJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=CheckoutCondition.TABLE)
public class CheckoutCondition extends ModelAbstract<CheckoutCondition>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="log_check_out_conditions";

	@ManyToOne
	@JoinColumn(name = "log_id")	
	private Log log;
	
	@Column(name = "completed", length=1, columnDefinition="CHAR")
	/*//@AuditableField(columnAlias="Completed", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})*/
	private String completed;
	
	@Column(name = "check_order")
	private Integer checkOrder;
	
	@Column(name = "checkout_condition")
	/*//@AuditableField(columnAlias="Checkout Condition")*/
	private String checkoutCondition;

	public Log getLog() {
		return log;
	}

	public void setLog(Log log) {
		this.log = log;
	}

	public boolean isCompleted() {
		return completed!=null && completed.equals("Y");
	}

	public void setCompleted(boolean isCompleted) {
		this.completed = isCompleted?"Y":"N";
	}

	public Integer getCheckOrder() {
		return checkOrder;
	}

	public void setCheckOrder(Integer checkOrder) {
		this.checkOrder = checkOrder;
	}

	public String getCheckoutCondition() {
		return checkoutCondition;
	}

	public void setCheckoutCondition(String checkoutCondition) {
		this.checkoutCondition = checkoutCondition;
	}	
}
