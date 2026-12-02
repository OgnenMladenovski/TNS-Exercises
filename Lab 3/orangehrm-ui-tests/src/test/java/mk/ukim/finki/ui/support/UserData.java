package mk.ukim.finki.ui.support;

import java.util.UUID;

public record UserData(String role, String employeeHint, String status, String username, String password, String confirmPassword) {

    //New random username every time
    public static UserData unique() {
        String username = "lab3_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        return new UserData("ESS", "a", "Enabled", username, "Test@12345", "Test@12345");
    }

    public UserData withRole(String role) {
        return new UserData(role, employeeHint, status, username, password, confirmPassword);
    }

    public UserData withStatus(String status) {
        return new UserData(role, employeeHint, status, username, password, confirmPassword);
    }

    public UserData withUsername(String username) {
        return new UserData(role, employeeHint, status, username, password, confirmPassword);
    }

    public UserData withConfirmPassword(String confirmPassword) {
        return new UserData(role, employeeHint, status, username, password, confirmPassword);
    }
}