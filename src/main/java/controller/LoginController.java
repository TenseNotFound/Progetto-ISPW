package controller;

import config.Session;
import enumeration.Role;

public class LoginController {

    public boolean isLoggedAs(Role role) {
        return Session.getInstance().isLoggedAs(role);
    }

    public boolean isDirectorLogged() {
        return Session.getInstance().isLoggedAs(Role.DIRETTORE);
    }
}
