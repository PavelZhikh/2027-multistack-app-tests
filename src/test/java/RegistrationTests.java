import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationTests extends TestBase {

    @Test
    @Disabled("todo: add random username generation")
    void successfulRegistrationTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldHave(text("Welcome, user1!"));
    }

    @Test
    void existingUserTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldHave(text("Username already taken"));
    }

    @Test
    void twoDifferentPasswordsRegistrationTests() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("firstpassword");
        $("[data-testid=confirm-password-input]").setValue("secondpassword").pressEnter();

        $("[data-testid=register-error-message]").shouldHave(text("Passwords do not match"));
    }

    @Test
    void EmptyInputsRegistrationTests() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("");
        $("[data-testid=register-password-input]").setValue("");
        $("[data-testid=confirm-password-input]").setValue("").pressEnter();

        $("[data-testid=register-error-message]").shouldHave(text("Login and password are required (minimum 3 and 6 characters)"));
    }
}
