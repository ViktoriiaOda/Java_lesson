import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import testData.Gender;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;
import static testData.TestData.*;

@DisplayName("Тесты на форму регистрации")
public class RegistrationTest extends TestBase {

    @Test
    @Tags({
            @Tag("SMOKE"),
            @Tag("WEB"),
    })
    @DisplayName("Проверка успешной регистрации с заполнением всех полей")
    void successfulRegistrationAllFieldsTest() {
        open("/automation-practice-form");
        $("#fixedban button[aria-label='Close']").shouldBe(visible).click();

        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userEmail").setValue(userEmail);
        $("#genterWrapper").$(byText(Gender.FEMALE.getValue())).click();
        $("#userNumber").setValue(userNumber);

        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").selectOptionContainingText("2000");
        $(".react-datepicker__month-select").selectOptionContainingText("July");
        $("#datepickerDays").$(byText("11")).click();

        $("#subjectsWrapper").click();
        $$("#subjectsDropdown div").findBy(text("Arts")).scrollTo().click();
        $("#hobbiesWrapper").$(byText("Sports")).click();
        $("#hobbiesWrapper").$(byText("Music")).click();
        $("input[type='file']").uploadFromClasspath("foto.jpg");

        $("#currentAddress").setValue("Первая строка\nВторая строка\nТретья строка\nСтрока №4");
        $("#state").click();
        $$("#stateCity-wrapper").findBy(text("Haryana")).click();
        $("#city").click();
        $$("#stateCity-wrapper").findBy(text("Karnal")).click();

        $("#submit").click();

        $("#example-modal-sizes-title-lg").shouldBe(visible).shouldHave(exactText("Thanks for submitting the form"));
        $("#resultBody").$(byText("Student Name")).sibling(0).shouldHave(text(firstName + " " + lastName));
        $("#resultBody").$(byText("Student Email")).sibling(0).shouldHave(text(userEmail));
        $("#resultBody").$(byText("Gender")).sibling(0).shouldHave(text(Gender.FEMALE.getValue()));
        $("#resultBody").$(byText("Mobile")).sibling(0).shouldHave(text(userNumber));
        $("#resultBody").$(byText("Date of Birth")).sibling(0).shouldHave(text("11 Jul 2000"));
        $("#resultBody").$(byText("Subjects")).sibling(0).shouldHave(text("Arts"));
        $("#resultBody").$(byText("Hobbies")).sibling(0).shouldHave(text("Sports, Music"));
        $("#resultBody").$(byText("Picture")).sibling(0).shouldHave(text("foto.jpg"));
        $("#resultBody").$(byText("Address")).sibling(0).shouldHave(text("Первая строка Вторая строка Третья строка Строка №4"));
        $("#resultBody").$(byText("State and City")).sibling(0).shouldHave(text("Haryana Panipat"));
    }

    @Test
    @Tags({
            @Tag("SMOKE"),
            @Tag("WEB"),
    })
    @DisplayName("Проверка успешной регистрации с заполнением только обязательных полей")
    void successfulRegistrationRequiredFieldsTest() {
        open("/automation-practice-form");
        $("#fixedban button[aria-label='Close']").shouldBe(visible).click();

        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText(Gender.MALE.getValue())).click();
        $("#userNumber").setValue(userNumber);
        $("#submit").scrollTo().click();

        $("#example-modal-sizes-title-lg").shouldBe(visible).shouldHave(exactText("Thanks for submitting the form"));
        $("#resultBody").$(byText("Student Name")).sibling(0).shouldHave(text(firstName + " " + lastName));
        $("#resultBody").$(byText("Student Email")).sibling(0).shouldHave(text("-"));
        $("#resultBody").$(byText("Gender")).sibling(0).shouldHave(text(Gender.MALE.getValue()));
        $("#resultBody").$(byText("Mobile")).sibling(0).shouldHave(text(userNumber));
        $("#resultBody").$(byText("Date of Birth")).sibling(0).shouldHave(text("-"));
        $("#resultBody").$(byText("Subjects")).sibling(0).shouldHave(text("-"));
        $("#resultBody").$(byText("Hobbies")).sibling(0).shouldHave(text("-"));
        $("#resultBody").$(byText("Picture")).sibling(0).shouldHave(text("-"));
        $("#resultBody").$(byText("Address")).sibling(0).shouldHave(text("-"));
        $("#resultBody").$(byText("State and City")).sibling(0).shouldHave(text("-"));
    }

    @ValueSource(strings = {
            "900143143",
            "900143143h",
            "900-143143"
    })
    @ParameterizedTest(name = "Для невалидного номера {0} должен отвечать ошибкой")
    void checkNumberOfDigitsMobileTest(String numberInvalid) {
        open("/automation-practice-form");
        $("#fixedban button[aria-label='Close']").shouldBe(visible).click();
        $("#userNumber").setValue(numberInvalid);
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText(Gender.MALE.getValue())).click();

        $("#submit").scrollTo().click();
        $("#formError").shouldBe(visible)
                .shouldHave(exactText("Please fill required fields and enter a valid 10-digit mobile number."));
    }

    @EnumSource(Gender.class)
    @ParameterizedTest(name = "Проверка заполнения пола значением {0}")
    void checkGenderTest(Gender gender) {
        open("/automation-practice-form");
        $("#fixedban button[aria-label='Close']").shouldBe(visible).click();
        $("#userNumber").setValue(userNumber);
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText(gender.getValue())).click();

        $("#submit").scrollTo().click();
        $("#resultBody").$(byText("Gender")).sibling(0).shouldHave(text(gender.getValue()));
    }

    @Test
    @DisplayName("Проверка ошибки регистрации с незаполненными полями")
    void checkEmptyFieldsTest() {
        open("/automation-practice-form");
        $("#fixedban button[aria-label='Close']").shouldBe(visible).click();

        $("#submit").scrollTo().click();
        $("#formError").shouldBe(visible)
                .shouldHave(exactText("Please fill required fields and enter a valid 10-digit mobile number."));
    }
}
