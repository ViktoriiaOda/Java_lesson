package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import tests.testData.Gender;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tests.testData.TestData.*;
import static utils.RandomUtils.*;

@DisplayName("Тесты на форму регистрации")
public class RegistrationTest extends TestBase {

    String firstName,
            lastName,
            userEmail,
            userNumber,
            userAddress;

    @BeforeEach
    void prepareRandomDate() {
        firstName = faker.name().firstName();
        lastName = faker.name().lastName();
        userEmail = getRandomEmail();
        userNumber = getRandomPhone();
        userAddress = faker.address().fullAddress();
    }

    @Test
    @Tags({
            @Tag("SMOKE"),
            @Tag("WEB"),
    })
    @DisplayName("Проверка успешной регистрации с заполнением всех полей")
    void successfulRegistrationAllFieldsTest() {

        registrationPage
                .openPage()
                .typeFirstName(firstName)
                .typeLastName(lastName)
                .typeUserEmail(userEmail)
                .setGender(Gender.FEMALE.getValue())
                .typeUserNumber(userNumber)
                .selectBirth(year, month, day)
                .subjectsWrapper(subjectArts)
                .hobbiesWrapper(hobbiesSports)
                .hobbiesWrapper(hobbiesMusic)
                .fileInput(picture)
                .typeAddress(userAddress)
                .setState(userStateHaryana)
                .setCity(userCityKarnal)
                .pressSubmit();

        assertEquals(registrationPage.formSubmiting(), messageSubmitting);
        result.checkResult("Student Name", (firstName + " " + lastName));
        result.checkResult("Student Email", userEmail);
        result.checkResult("Gender", (Gender.FEMALE.getValue()));
        result.checkResult("Mobile", userNumber);
        result.checkResult("Date of Birth", (day + " " + month.substring(0, 3) + " " + year));
        result.checkResult("Subjects", subjectArts);
        result.checkResult("Hobbies", (hobbiesSports + ", " + hobbiesMusic));
        result.checkResult("Picture", picture);
        result.checkResult("Address", userAddress);
        result.checkResult("State and City", (userStateHaryana + " " + userCityKarnal));
    }

    @Test
    @Tags({
            @Tag("SMOKE"),
            @Tag("WEB"),
    })
    @DisplayName("Проверка успешной регистрации с заполнением только обязательных полей")
    void successfulRegistrationRequiredFieldsTest() {
        registrationPage
                .openPage()
                .typeFirstName(firstName)
                .typeLastName(lastName)
                .setGender(Gender.MALE.getValue())
                .typeUserNumber(userNumber)
                .pressSubmit();

        assertEquals(registrationPage.formSubmiting(), messageSubmitting);
        result.checkResult("Student Name", (firstName + " " + lastName));
        result.checkResult("Student Email", dash);
        result.checkResult("Gender", (Gender.MALE.getValue()));
        result.checkResult("Mobile", userNumber);
        result.checkResult("Date of Birth", dash);
        result.checkResult("Subjects", dash);
        result.checkResult("Hobbies", dash);
        result.checkResult("Picture", dash);
        result.checkResult("Address", dash);
        result.checkResult("State and City", dash);
    }

    @ValueSource(strings = {
            "900143143",
            "900143143h",
            "900-143143"
    })
    @ParameterizedTest(name = "Для невалидного номера {0} должен отвечать ошибкой")
    void checkNumberOfDigitsMobileTest(String numberInvalid) {
        String error = registrationPage
                .openPage()
                .typeUserNumber(numberInvalid)
                .typeFirstName(firstName)
                .typeLastName(lastName)
                .setGender(Gender.MALE.getValue())
                .pressSubmit()
                .textFormError();
        assertEquals(error, errorMessage);
    }

    @EnumSource(Gender.class)
    @ParameterizedTest(name = "Проверка заполнения пола значением {0}")
    void checkGenderTest(Gender gender) {
        registrationPage
                .openPage()
                .typeUserNumber(userNumber)
                .typeFirstName(firstName)
                .typeLastName(lastName)
                .setGender(gender.getValue())
                .pressSubmit();
        result.checkResult("Gender", gender.getValue());
    }

    @CsvSource(value = {
            "NCR , Delhi Gurgaon Noida",
            "Uttar Pradesh , Agra Lucknow Merrut",
            "Haryana , Karnal Panipat",
            "Rajasthan , Jaipur Jaiselmer"
    })
    @ParameterizedTest(name = "Для штата {0} должны быть города {1}")
    void searchStateCityTest(String state, String city) {
        String checkCity = registrationPage
                .openPage()
                .setState(state)
                .cityBox();
        assertEquals(checkCity, city);
    }

    @Test
    @DisplayName("Проверка ошибки регистрации с незаполненными полями")
    void checkEmptyFieldsTest() {
        String error = registrationPage
                .openPage()
                .pressSubmit()
                .textFormError();
        assertEquals(error, errorMessage);
    }
}
