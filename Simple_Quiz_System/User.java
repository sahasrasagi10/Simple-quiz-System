package Simple_Quiz_System;

public abstract class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    protected String getPassword() { // allow subclasses to access
        return password;
    }

    public boolean checkPassword(String pwd) {
        return password.equals(pwd);
    }
}
