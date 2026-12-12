package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import tests.testData.Gender;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;
import static tests.testData.TestData.*;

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
        $(".react-datepicker__year-select").selectOptionContainingText(year);
        $(".react-datepicker__month-select").selectOptionContainingText(month);
        $("#datepickerDays").$(byText(day)).click();

        $("#subjectsWrapper").click();
        $$("#subjectsDropdown div").findBy(text(subjectArts)).scrollTo().click();
        $("#hobbiesWrapper").$(byText(hobbiesSports)).click();
        $("#hobbiesWrapper").$(byText(hobbiesMusic)).click();
        $("input[type='file']").uploadFromClasspath(picture);

        $("#currentAddress").setValue(userAddress);
        $("#state").click();
        $("#stateCity-wrapper").$(byText(userStateHaryana)).click();
        $("#city").click() ;
        $("#stateCity-wrapper").$(byText(userCityKarnal)).click();

        $("#submit").click();

        $("#example-modal-sizes-title-lg").shouldBe(visible).shouldHave(exactText(messageSubmitting));
        $("#resultBody").$(byText("Student Name")).sibling(0).shouldHave(text(firstName + " " + lastName));
        $("#resultBody").$(byText("Student Email")).sibling(0).shouldHave(text(userEmail));
        $("#resultBody").$(byText("Gender")).sibling(0).shouldHave(text(Gender.FEMALE.getValue()));
        $("#resultBody").$(byText("Mobile")).sibling(0).shouldHave(text(userNumber));
        $("#resultBody").$(byText("Date of Birth")).sibling(0).shouldHave(text(day + " " + month.substring(0,3) + " " + year));
        $("#resultBody").$(byText("Subjects")).sibling(0).shouldHave(text(subjectArts));
        $("#resultBody").$(byText("Hobbies")).sibling(0).shouldHave(text(hobbiesSports + ", " + hobbiesMusic));
        $("#resultBody").$(byText("Picture")).sibling(0).shouldHave(text(picture));
        $("#resultBody").$(byText("Address")).sibling(0).shouldHave(text(userAddress));
        $("#resultBody").$(byText("State and City")).sibling(0).shouldHave(text(userStateHaryana + " " + userCityKarnal));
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

        $("#example-modal-sizes-title-lg").shouldBe(visible).shouldHave(exactText(messageSubmitting));
        $("#resultBody").$(byText("Student Name")).sibling(0).shouldHave(text(firstName + " " + lastName));
        $("#resultBody").$(byText("Student Email")).sibling(0).shouldHave(text(dash));
        $("#resultBody").$(byText("Gender")).sibling(0).shouldHave(text(Gender.MALE.getValue()));
        $("#resultBody").$(byText("Mobile")).sibling(0).shouldHave(text(userNumber));
        $("#resultBody").$(byText("Date of Birth")).sibling(0).shouldHave(text(dash));
        $("#resultBody").$(byText("Subjects")).sibling(0).shouldHave(text(dash));
        $("#resultBody").$(byText("Picture")).sibling(0).shouldHave(text(dash));
        $("#resultBody").$(byText("Address")).sibling(0).shouldHave(text(dash));
        $("#resultBody").$(byText("State and City")).sibling(0).shouldHave(text(dash));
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
        $("#formError").shouldBe(visible).shouldHave(exactText(errorMessage));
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
        $("#formError").shouldBe(visible).shouldHave(exactText(errorMessage));
    }
}
