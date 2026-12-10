package domain;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Admin implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    private String email;
    private String name;
    private String pass;

    public Admin() {}

    public Admin(String email, String name, String pass) {
        this.email = email;
        this.name = name;
        this.pass = pass;
    }

    public String getEmail() {
        return email;
    }

    public String getPass() {
        return pass;
    }

    public String getName() {
        return name;
    }
}