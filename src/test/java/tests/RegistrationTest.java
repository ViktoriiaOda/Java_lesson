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

        String ckeckFormSubmiting = registrationPage.formSubmiting();
        String checkName = registrationPage.resultName();
        String checkEmail = registrationPage.resultEmail();
        String checkGender = registrationPage.resultGender();
        String checkMobile = registrationPage.resultMobile();
        String checkBirth = registrationPage.resultBirth();
        String checkSubjects = registrationPage.resultSubjects();
        String checkHobbies = registrationPage.resultHobbies();
        String checkPicture = registrationPage.resultPicture();
        String checkAddress = registrationPage.resultAddress();
        String checkStateCity = registrationPage.resultStateCity();

        assertEquals(ckeckFormSubmiting, messageSubmitting);
        assertEquals(checkName, (firstName + " " + lastName));
        assertEquals(checkEmail, userEmail);
        assertEquals(checkGender, (Gender.FEMALE.getValue()));
        assertEquals(checkMobile, userNumber);
        assertEquals(checkBirth, (day + " " + month.substring(0, 3) + " " + year));
        assertEquals(checkSubjects, subjectArts);
        assertEquals(checkHobbies, (hobbiesSports + ", " + hobbiesMusic));
        assertEquals(checkPicture, picture);
        assertEquals(checkAddress, userAddress);
        assertEquals(checkStateCity, (userStateHaryana + " " + userCityKarnal));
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

        String ckeckFormSubmiting = registrationPage.formSubmiting();
        String checkName = registrationPage.resultName();
        String checkEmail = registrationPage.resultEmail();
        String checkGender = registrationPage.resultGender();
        String checkMobile = registrationPage.resultMobile();
        String checkBirth = registrationPage.resultBirth();
        String checkSubjects = registrationPage.resultSubjects();
        String checkHobbies = registrationPage.resultHobbies();
        String checkPicture = registrationPage.resultPicture();
        String checkAddress = registrationPage.resultAddress();
        String checkStateCity = registrationPage.resultStateCity();

        assertEquals(ckeckFormSubmiting, messageSubmitting);
        assertEquals(checkName, (firstName + " " + lastName));
        assertEquals(checkEmail, dash);
        assertEquals(checkGender, (Gender.MALE.getValue()));
        assertEquals(checkMobile, userNumber);
        assertEquals(checkBirth, dash);
        assertEquals(checkSubjects, dash);
        assertEquals(checkHobbies, dash);
        assertEquals(checkPicture, dash);
        assertEquals(checkAddress, dash);
        assertEquals(checkStateCity, dash);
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
        String checkGender = registrationPage
                .openPage()
                .typeUserNumber(userNumber)
                .typeFirstName(firstName)
                .typeLastName(lastName)
                .setGender(gender.getValue())
                .pressSubmit()
                .resultGender();
        assertEquals(checkGender, gender.getValue());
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
