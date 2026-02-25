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
@Table(name=Customer.TABLE)
@NamedQueries({@NamedQuery(name=Customer.QUERY_FIND_ALL, query="SELECT c FROM Customer c "
		+ "WHERE c.user = :user ORDER BY c.customer")})
public class Customer extends ModelAbstract<Customer>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="customers";
	
	public static final String QUERY_FIND_ALL = "Customer.findAll";
	
	public static final String PARAM_USER = "user";
	
	@Column(name = "customer", length=30, nullable=false)
	/*//@AuditableField(columnAlias="Customer")*/
	private String customer;
	
	@ManyToOne
	@JoinColumn(name = "user_id")	
	private User user;

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
