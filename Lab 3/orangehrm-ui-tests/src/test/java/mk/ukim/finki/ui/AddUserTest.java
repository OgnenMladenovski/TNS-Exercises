package mk.ukim.finki.ui;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import mk.ukim.finki.ui.pages.AddUserPage;
import mk.ukim.finki.ui.pages.SystemUsersPage;
import mk.ukim.finki.ui.support.UiTest;
import mk.ukim.finki.ui.support.UserData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AddUserTest extends UiTest {

    // Successful scenario - user with valid data appears in the list with the chosen role and status
    @ParameterizedTest
    @CsvSource({"ESS, Enabled", "Admin, Disabled"})
    void addUserWithValidData(String role, String status) {
        UserData user = UserData.unique().withRole(role).withStatus(status);

        SystemUsersPage users = openSystemUsers().addUser().fill(created(user)).saveValid();
        users.filterUsername(user.username()).search();

        assertEquals(List.of(user.username(), role, status), users.rowFor(user.username()));
    }

    // Unsuccessful scenario - empty form, all required fields are marked
    @Test
    void rejectEmptyForm() {
        AddUserPage form = openSystemUsers().addUser().saveInvalid();

        assertAll(
                () -> assertEquals("Required", form.error("User Role")),
                () -> assertEquals("Required", form.error("Employee Name")),
                () -> assertEquals("Required", form.error("Status")),
                () -> assertEquals("Required", form.error("Username")),
                () -> assertEquals("Required", form.error("Password")));
    }

    // Unsuccessful scenario - password and confirm password are different
    @Test
    void rejectMismatchedPasswords() {
        UserData user = UserData.unique().withConfirmPassword("Other@12345");

        AddUserPage form = openSystemUsers().addUser().fill(user).saveInvalid();

        assertEquals("Passwords do not match", form.error("Confirm Password"));
    }

    // Unsuccessful scenario - username shorter than 5 characters
    @Test
    void rejectShortUsername() {
        UserData user = UserData.unique().withUsername("ab");

        AddUserPage form = openSystemUsers().addUser().fill(user).saveInvalid();

        assertEquals("Should be at least 5 characters", form.error("Username"));
    }

    // Unsuccessful scenario - username that already exists (the demo Admin user)
    @Test
    void rejectDuplicateUsername() {
        UserData user = UserData.unique().withUsername("Admin");

        AddUserPage form = openSystemUsers().addUser().fill(user).saveInvalid();

        assertTrue(form.showsError("Username", "Already exists"));
    }

    // Unsuccessful scenario - Cancel returns to the list without saving the user
    @Test
    void cancelDoesNotCreateUser() {
        UserData user = UserData.unique();

        SystemUsersPage users = openSystemUsers().addUser().fill(user).cancel();
        users.filterUsername(user.username()).search();

        assertEquals("No Records Found", users.recordsFound());
    }
}