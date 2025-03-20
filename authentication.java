/*
author: cl686 Christopher Lau
login and out function
*/

import java.sql.*;
import java.util.Optional;
import javax.swing.*;
import javax.swing.SwingUtilities;

public class Authentication {
    private final DBManager dbManager;

    public Authentication(DBManager dbManager) {
        this.dbManager = dbManager;
    }

    public String login(String username, String password) {
        String result = Optional.ofNullable(dbManager.getPassword(username))
                .filter(pass -> pass.equals(password))
                .map(pass -> "welcome, " + username + "!")
                .orElse("invalid credentials");

        if (result.startsWith("welcome")) {
            SwingUtilities.invokeLater(() -> {
                new MainGUI(dbManager);
            });
        } else {
            JOptionPane.showMessageDialog(null, "Invalid credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
        return result;
    }

    public String logout() {
        System.out.println("User has logged out.");
        return "User has logged out.";
    }

    public static void main(String[] args) {
        DBManager dbManager = new DBManager();
        Authentication auth = new Authentication(dbManager);

        String username = JOptionPane.showInputDialog("Enter Username:");
        String password = JOptionPane.showInputDialog("Enter Password:");
        System.out.println(auth.login(username, password));
    }
}
