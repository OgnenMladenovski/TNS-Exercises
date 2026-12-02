package mk.ukim.finki.ui;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import mk.ukim.finki.ui.pages.SystemUsersPage;
import mk.ukim.finki.ui.support.UiTest;
import mk.ukim.finki.ui.support.UserData;
import org.junit.jupiter.api.Test;

class SearchUserTest extends UiTest {

    // Successful scenario - exact username returns only that user
    @Test
    void searchByUsername() {
        UserData user = UserData.unique();
        SystemUsersPage users = createUser(user);

        users.filterUsername(user.username()).search();

        assertEquals("(1) Record Found", users.recordsFound());
        assertEquals(List.of(user.username()), users.usernames());
    }

    // Successful scenario - username and matching role
    @Test
    void filterByUsernameAndMatchingRole() {
        UserData user = UserData.unique().withRole("ESS");
        SystemUsersPage users = createUser(user);

        users.filterUsername(user.username()).filterRole("ESS").search();

        assertEquals(List.of(user.username()), users.usernames());
    }

    // Unsuccessful scenario - username and different role finds nothing
    @Test
    void filterByUsernameAndOtherRoleFindsNothing() {
        UserData user = UserData.unique().withRole("ESS");
        SystemUsersPage users = createUser(user);

        users.filterUsername(user.username()).filterRole("Admin").search();

        assertEquals("No Records Found", users.recordsFound());
    }

    // Successful with status Disabled and Unsuccessful scenario with status Enabled
    @Test
    void filterByStatus() {
        UserData user = UserData.unique().withStatus("Disabled");
        SystemUsersPage users = createUser(user);

        users.filterUsername(user.username()).filterStatus("Disabled").search();
        assertEquals(List.of(user.username()), users.usernames());

        users.filterStatus("Enabled").search();
        assertEquals("No Records Found", users.recordsFound());
    }

    // Successful scenario - role filter alone shows only users with that role
    @Test
    void filterByRoleShowsOnlyThatRole() {
        SystemUsersPage users = openSystemUsers().filterRole("Admin").search();

        List<String> roles = users.roles();
        assertFalse(roles.isEmpty());
        assertTrue(roles.stream().allMatch("Admin"::equals));
    }

    // Unsuccessful scenario - username that does not exist
    @Test
    void searchUnknownUsernameShowsNoRecords() {
        SystemUsersPage users = openSystemUsers().filterUsername(UserData.unique().username()).search();

        assertEquals("No Records Found", users.recordsFound());
    }

    // Successful scenario - Reset clears all filters
    @Test
    void resetClearsFilters() {
        SystemUsersPage users = openSystemUsers().filterUsername("Admin").filterRole("Admin");

        users.reset();

        assertAll(
                () -> assertEquals("", users.usernameFilter()),
                () -> assertEquals("-- Select --", users.roleFilter()));
    }
}