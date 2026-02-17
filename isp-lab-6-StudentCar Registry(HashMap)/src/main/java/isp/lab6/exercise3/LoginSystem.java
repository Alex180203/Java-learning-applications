package isp.lab6.exercise3;

import java.util.HashSet;
import java.util.Set;

public class LoginSystem {
    private Set<User> users= new HashSet<>();
    private OnlineStore store;

    public LoginSystem(OnlineStore store) {
        this.store = store;
    }

    public void setStore(OnlineStore store) {
        if(store==null){
            store=new OnlineStore();
        }
        else {
            this.store = store;
        }
    }

    public boolean login(String username,String password) {
        User user ;
        return users.stream()
                .filter(user1->user1!=null && user1.getPassword()!=null && user1.getUsername()!=null
                        && user1.getPassword().equals(password) && user1.getUsername().equals(username))
                .findFirst()
                .map(user1 -> {
                    store.addSession(user1.getUsername());
                    return true;
                })///transforms the user in a boolean
                .orElse(false);

    }
    public void register(String username,String password){
        User user = new User(username, password);
        users.add(user);
        System.out.println("The user has been registered!!");

    }
    public boolean logout(String username){
        User user;
        user=users.stream()
                .filter(user1->user1!=null && user1.getUsername()!=null && user1.getUsername().equals(username))
                .findFirst()
                .orElse(null);
        if(user!=null){
            System.out.println("The user has been deconected!!");
            return true;
        }
        return false;
    }
}
