
import java.io.Serial;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import annotation.Eager;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;


@Named
@ApplicationScoped
@Eager
public class UserStore {
	@Serial
    private static final long serialVersionUID = 1L;

    private Map<String, User> users = new HashMap<String, User>();

    @PostConstruct
    private void init() {
    	User a= new User("userA", "passwordA", "Max Mustermann", LocalDate.of(2000, 1, 1), "Musterstraße 1");
    	User b= new User("userB", "passwordB", "Ivan Ivanov", LocalDate.of(1999, 12, 31), "Beispielweg 1");
        add(a.getLoginname(), a);
        add(b.getLoginname(), b);
    }

    public synchronized Map<String, User> getUsers() {
        return users;
    }

    public synchronized boolean add(String loginname, User user) {
        return users.put(loginname, user) != null;
    }

    public synchronized boolean containsUserByLoginname(String loginname) {
        return users.containsKey(loginname);
    }
    
    public synchronized User getUserByLoginname(String loginname) {
        return users.get(loginname);
    }
}