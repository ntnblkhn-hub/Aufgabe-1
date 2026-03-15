
import jakarta.enterprise.context.Dependent;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;   
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@Dependent
@FacesValidator(value = "loginnameValidator", managed = true)
public class LoginnameValidator implements Validator<String> {

    @Inject
    private UserStore userStore;

    public void validate(FacesContext fctx, UIComponent component, String loginname)
            throws ValidatorException {
        if (!userStore.containsUserByLoginname(loginname)) {
           FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR,
               "No such Login.", "Login does not exist, please enter existing one.");
           throw new ValidatorException(msg);
        }
    }

}