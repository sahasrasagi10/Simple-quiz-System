package Simple_Quiz_System;

public class Participant extends User {
    private String name;
    private String rollNo;

    public Participant(String username, String password, String name, String rollNo) {
        super(username, password);
        this.name = name;
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getPasswordPlain() {
        return getPassword(); // calls protected method in User
    }

}
