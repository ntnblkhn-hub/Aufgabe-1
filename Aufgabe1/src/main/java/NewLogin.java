import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class NewLogin {
	@Inject
    FacesContext fctx;

    @Inject
    private UserStore userStore;

    @Inject
    SessionData sessionData;
    
    private User user;
    
    public NewLogin() {
    	user = sessionData.getCurrentUser();
    }
    
    public User getUser() {
    	return sessionData.getCurrentUser();
    }

    public String login() {
        boolean success = userStore.containsUserByLoginname(user.getLoginname()) 
        		&& userStore.getUserByLoginname(user.getLoginname()).getPassword().equals(user.getPassword());
        if (success) {
        	user = userStore.getUserByLoginname(user.getLoginname());
            return "profile";
        } else {
            FacesMessage fmsg = new FacesMessage(
            		"Login does not exist, please enter existing one.");
            fmsg.setSeverity(FacesMessage.SEVERITY_ERROR);
            fctx.addMessage("login:id", fmsg);
            return null;
        }
    }
    
    public String logout() {
    	sessionData.logout();
    	return "index";
    }
    
    public String edit() {
    	return "edit";
    }
}