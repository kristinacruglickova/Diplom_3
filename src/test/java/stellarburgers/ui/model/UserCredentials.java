package stellarburgers.ui.model;

public class UserCredentials {

    private final String name;
    private final String email;
    private final String password;

    public UserCredentials(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
