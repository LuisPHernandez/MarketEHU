package web.bean;

import java.io.Serializable;

import domain.Seller;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import businesslogic.BLFacade;
import domain.Admin;

@Named("login")
@SessionScoped
public class LoginBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String password;

    private String userEmail;
    private String userName;

    private boolean admin;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getUserName() {
        return userName;
    }

    public boolean isLoggedIn() {
        return userEmail != null;
    }

    public boolean isAdmin() {
        return admin;
    }

    public String login() {
        BLFacade facade = FacadeBean.getBusinessLogic();

        Seller seller = facade.isLogged(name, password);
        if (seller != null) {
            password = null;
            startSession(seller);
            return "ok";
        }

        Admin adminUser = facade.isAdmin(name, password);
        password = null;
        if (adminUser != null) {
            startAdminSession(adminUser);
            return "admin";
        }

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Usuario o contraseña incorrectos.", null));
        return null;
    }

    public void startSession(Seller seller) {
        this.userEmail = seller.getEmail();
        this.userName = seller.getName();
    }

    private void startAdminSession(Admin adminUser) {
        this.admin = true;
        this.userName = adminUser.getName();
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "Main?faces-redirect=true";
    }
}