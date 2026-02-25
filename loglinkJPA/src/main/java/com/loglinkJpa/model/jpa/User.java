package com.loglinkJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=User.TABLE)
@NamedQueries({@NamedQuery(name=User.QUERY_FIND_BY_USERNAME_PASSWORD, 
							query="SELECT u FROM User u WHERE u.userName = :userName AND u.password = :password")})
public class User extends ModelAbstract<User> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="users";
	
	public static final String QUERY_FIND_BY_USERNAME_PASSWORD ="User.queryFindByUsernamePassword";
	public static final String QUERY_FIND_BY_GROUP ="User.queryFindByGoup";
	
	public static final String PARAM_USERNAME = "userName";
	public static final String PARAM_PASSWORD = "password";
	public static final String PARAM_GROUP = "group";
	
	@Column(name = "username", length=60, nullable=false)
	/*//@AuditableField(columnAlias="User Name")*/
	private String userName;
	
	@Column(name = "userpass", length=60, nullable=false)
	/*//@AuditableField(columnAlias="Password", protectedField=true)*/
	private String password;
	
	@Column(name = "firstname", length=60, nullable=false)
	/*//@AuditableField(columnAlias="First Name")*/
	private String firstName;
	
	@Column(name = "lastname", length=60, nullable=false)
	/*//@AuditableField(columnAlias="Last Name")*/
	private String lastName;
	
	@Column(name = "email", length=60, nullable=false)
	/*//@AuditableField(columnAlias="Email")*/
	private String email;
	
	@Transient
	private transient String fullName;
	
	@Transient
	private transient boolean loggedIn;

	/**
	 * Create an instance of {@link User}
	 * @return
	 */
	public static User createInstance(String userName, String password, String firstName, String lastName, String email){
		User user = new User();
		
		user.setUserName(userName);
		user.setPassword(password);
		user.setFirstName(firstName);
		user.setLastName(lastName);
		user.setEmail(email);
		
		return user;
	}
	
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFullName() {
		fullName = firstName + " " + lastName;
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public boolean isLoggedIn() {
		return loggedIn;
	}

	public void setLoggedIn(boolean loggedIn) {
		this.loggedIn = loggedIn;
	}		
}
