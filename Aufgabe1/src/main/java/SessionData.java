import java.io.Serializable;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named
@SessionScoped
public class SessionData implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private User currentUser;
	
	public SessionData() {
		currentUser = new User(null, null);
	}
	
	public User getCurrentUser() {
		return currentUser;
	}
	
	public void setCurrentUser(User user) {
		currentUser = user;
	}
	
	public void logout() {
		currentUser = null;
	}
}