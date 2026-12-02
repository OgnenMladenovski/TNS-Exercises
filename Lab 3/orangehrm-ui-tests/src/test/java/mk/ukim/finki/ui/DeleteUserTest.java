package mk.ukim.finki.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import mk.ukim.finki.ui.pages.SystemUsersPage;
import mk.ukim.finki.ui.support.UiTest;
import mk.ukim.finki.ui.support.UserData;
import org.junit.jupiter.api.Test;

class DeleteUserTest extends UiTest {

    // Successful scenario - user created by this test is deleted and can no longer be found
    @Test
    void deleteCreatedUser() {
        UserData user = UserData.unique();
        SystemUsersPage users = createUser(user).filterUsername(user.username()).search();

        users.delete(user.username()).confirm();

        assertEquals("Successfully Deleted", users.toast());
        users.search();
        assertEquals("No Records Found", users.recordsFound());
    }

    // Unsuccessful scenario - "No, Cancel" keeps the user
    @Test
    void cancelDeleteKeepsUser() {
        UserData user = UserData.unique();
        SystemUsersPage users = createUser(user).filterUsername(user.username()).search();

        users.delete(user.username()).cancel();

        users.search();
        assertEquals(List.of(user.username()), users.usernames());
    }

    // Successful scenario - only the selected user is deleted, the other one stays
    @Test
    void deleteOnlySelectedUser() {
        UserData first = UserData.unique();
        UserData second = UserData.unique();
        SystemUsersPage users = createUser(first).addUser().fill(created(second)).saveValid();

        users.filterUsername(first.username()).search().delete(first.username()).confirm();

        users.filterUsername(second.username()).search();
        assertEquals(List.of(second.username()), users.usernames());
        users.filterUsername(first.username()).search();
        assertEquals("No Records Found", users.recordsFound());
    }
}