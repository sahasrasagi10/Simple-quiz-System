package Simple_Quiz_System;

import java.io.*;
import java.util.*;

public class AuthService {

    private Map<String, Participant> users = new HashMap<>();
    private static final String USER_FILE = "users.csv";

    public AuthService() {
        loadUsersFromFile();
    }

    // ------------- LOAD EXISTING USERS FROM FILE -------------
    private void loadUsersFromFile() {
        File file = new File(USER_FILE);

        if (!file.exists()) {
            // no users yet, you can optionally add a default user
            // users.put("saha", new Participant("saha", "1234", "Sahasra", "230001"));

            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String username = data[0];
                    String password = data[1];
                    String name = data[2];
                    String roll = data[3];

                    users.put(username, new Participant(username, password, name, roll));
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    // ------------- SIGN UP -------------
    public void signup(Scanner sc) {
        System.out.print("\nChoose a username: ");
        String username = sc.nextLine().trim();

        if (users.containsKey(username)) {
            System.out.println("Username already exists. Try another.");
            return;
        }

        System.out.print("Choose a password: ");
        String password = sc.nextLine().trim();

        System.out.print("Enter your full name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter your roll number: ");
        String roll = sc.nextLine().trim();

        Participant p = new Participant(username, password, name, roll);
        users.put(username, p);

        saveUserToFile(p);

        System.out.println("Account created successfully! You can now log in.\n");
    }

    // ------------- SAVE NEW USER TO FILE -------------
    private void saveUserToFile(Participant p) {
        try (FileWriter fw = new FileWriter(USER_FILE, true)) {
            fw.write(p.getUsername() + ","
                    + p.getPasswordPlain() + "," // see note below
                    + p.getName() + ","
                    + p.getRollNo() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    // ------------- LOGIN -------------
    public Participant login(Scanner sc) {
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("\nUsername: ");
            String username = sc.nextLine().trim();

            System.out.print("Password: ");
            String pwd = sc.nextLine().trim();

            Participant p = users.get(username);

            if (p != null && p.checkPassword(pwd)) {
                System.out.println("Login successful!\n");
                return p;
            }

            System.out.println("Invalid username or password. Try again.");
            attempts++;
        }

        return null;
    }
}
