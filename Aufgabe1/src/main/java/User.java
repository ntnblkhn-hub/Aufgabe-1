import java.time.LocalDate;

public class User {
	private String loginname;
	private String password;
	private String name;
	private LocalDate dateOfBirth;
	private String address;
	
	public User(String loginname, String password) {
		this.loginname = loginname;
		this.password = password;
	}
	
	public User(String loginname, String password, String name, LocalDate date, String address) {
		this.loginname = loginname;
		this.password = password;
		this.name = name;
		this.dateOfBirth = date;
		this.address = address;
	}
	
	public void setLoginname(String loginname) {
		this.loginname = loginname;
	}
	
	public String getLoginname() {
		return loginname;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setDateOfBirth(LocalDate date) {
		this.dateOfBirth = date;
	}
	
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}
	
	public void setAddress(String address) {
		this.address = address;
	}
	
	public String getAddress() {
		return address;
	}
	
}