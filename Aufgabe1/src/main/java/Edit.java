import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class Edit {

	@Inject
    SessionData sessionData;

    public User getUser() {
        return sessionData.getCurrentUser();
    }
    
    public String logout() {
    	return "index";
    }
    
    public String save() {
    	return "profile";
    }
}