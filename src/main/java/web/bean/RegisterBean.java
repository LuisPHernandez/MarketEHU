package web.bean;

import domain.Seller;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("register")
@RequestScoped
public class RegisterBean {

    @Inject
    private LoginBean login;

    private String name;
    private String email;
    private String password;
    private String confirmPassword;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String register() {
        if (!password.equals(confirmPassword)) {
            addError("Las contraseñas no coinciden.");
            return null;
        }

        Seller seller = FacadeBean.getBusinessLogic().isRegister(name, email, password, confirmPassword);
        if (seller == null) {
            addError("Ya existe un usuario con ese correo electrónico.");
            return null;
        }

        login.startSession(seller);
        return "ok";
    }

    private void addError(String message) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, message, null));
    }
}