package config;

import enumeration.Role;

import java.util.Objects;

public class Session {
    private static Session session;
    private String username;
    private Role role;

    private Session (){}

    public static synchronized Session getInstance(){
        if(session == null){
            session = new Session();
        }
        return session;
    }

    public void login(String username, Role role){
        if(username == null || username.isBlank()) throw  new IllegalArgumentException("Username cannot be blank!");
        this.username = username;
        this.role = Objects.requireNonNull(role, "Role cannot be null!");
    }

    public void logOut(){
        this.username = null;
        this.role = null;
    }

    public boolean isLogged(){
        return this.role!= null;
    }

    public boolean isLoggedAs(Role role){
        Objects.requireNonNull(role, "Role cannot be null!");
        return this.role == role;
    }

    public String getUsername(){return this.username;}

    public Role getRole() {
        return this.role;
    }
}
