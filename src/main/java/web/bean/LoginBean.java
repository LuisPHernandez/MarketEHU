package web.bean;

import java.io.Serializable;

import domain.Seller;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("login")
@SessionScoped
public class LoginBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String password;

    private String userEmail;
    private String userName;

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

    public String login() {
        Seller seller = FacadeBean.getBusinessLogic().isLogged(name, password);
        password = null;

        if (seller == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Usuario o contraseña incorrectos.", null));
            return null;
        }
        startSession(seller);
        return "ok";
    }

    public void startSession(Seller seller) {
        this.userEmail = seller.getEmail();
        this.userName = seller.getName();
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "Main?faces-redirect=true";
    }
}