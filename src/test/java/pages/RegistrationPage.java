package pages;

import com.codeborne.selenide.SelenideElement;
import pages.components.CalendarComponent;
import pages.components.ResultComponent;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationPage {
    CalendarComponent calendar = new CalendarComponent();
    ResultComponent result = new ResultComponent();

    private SelenideElement firstNameInput = $("#firstName");
    private SelenideElement lastNameInput = $("#lastName");
    private SelenideElement userEmailInput = $("#userEmail");
    private SelenideElement genderContainer = $("#genterWrapper");
    private SelenideElement userNumberInput = $("#userNumber");
    private SelenideElement fileInput = $("input[type='file']");
    private SelenideElement addressTextArea = $("#currentAddress");
    private SelenideElement stateSelect = $("#state");
    private SelenideElement citySelect = $("#city");
    private SelenideElement stateCityContainer = $("#stateCity-wrapper");
    private SelenideElement hobbiesWrapper = $("#hobbiesWrapper");
    private SelenideElement dateOfBirthInput = $("#dateOfBirthInput");
    private SelenideElement submitBtn = $("#submit");
    private SelenideElement formError = element("#formError");
    private SelenideElement formSubmiting = $("#example-modal-sizes-title-lg");

    public RegistrationPage() {
    }

    public RegistrationPage openPage() {
        open("/automation-practice-form");
        $("#fixedban button[aria-label='Close']").shouldBe(visible).click();

        return this;
    }

    public RegistrationPage typeFirstName(String value) {
        firstNameInput.setValue(value);

        return this;
    }

    public RegistrationPage typeLastName(String value) {
        lastNameInput.setValue(value);

        return this;
    }

    public RegistrationPage typeUserEmail(String value) {
        userEmailInput.setValue(value);

        return this;
    }

    public RegistrationPage typeUserNumber(String value) {
        userNumberInput.setValue(value);

        return this;
    }

    public RegistrationPage selectBirth(String year, String month, String day) {
        dateOfBirthInput.scrollTo().click();
        calendar.setDate(year, month, day);

        return this;
    }

    public RegistrationPage setGender(String value) {
        genderContainer.$(byText(value)).click();

        return this;
    }

    public RegistrationPage hobbiesWrapper(String value) {
        hobbiesWrapper.$(byText(value)).scrollTo().click();

        return this;
    }

    public RegistrationPage subjectsWrapper(String value) {
        $("#subjectsWrapper").scrollTo().click();
        $$("#subjectsDropdown div").findBy(text(value)).scrollTo().click();

        return this;
    }

    public RegistrationPage fileInput(String value) {
        fileInput.uploadFromClasspath(value);

        return this;
    }

    public RegistrationPage typeAddress(String value) {
        addressTextArea.scrollTo().setValue(value);

        return this;
    }

    public RegistrationPage setState(String value) {
        stateSelect.scrollTo().click();
        stateCityContainer.$(byText(value)).click();

        return this;
    }

    public RegistrationPage setCity(String value) {
        citySelect.click();
        stateCityContainer.$(byText(value)).click();

        return this;
    }

    public String cityBox() {
        citySelect.click();
        return stateCityContainer.scrollTo().getText().replace("\n" , " ");
    }

    public RegistrationPage pressSubmit() {
        submitBtn.scrollTo().click();

        return this;
    }

    public String textFormError() {
        return formError.shouldBe(visible).getText();
    }

    public String formSubmiting() {
        return formSubmiting.shouldBe(visible).getText();
    }

    public String resultName() {
        return result.checkResult("Student Name");
    }

    public String resultEmail() {
        return result.checkResult("Student Email");
    }

    public String resultGender() {
        return result.checkResult("Gender");
    }

    public String resultMobile() {
        return result.checkResult("Mobile");
    }

    public String resultBirth() {
        return result.checkResult("Date of Birth");
    }

    public String resultSubjects() {
        return result.checkResult("Subjects");
    }

    public String resultHobbies() {
        return result.checkResult("Hobbies");
    }

    public String resultPicture() {
        return result.checkResult("Picture");
    }

    public String resultAddress() {
        return result.checkResult("Address");
    }

    public String resultStateCity() {
        return result.checkResult("State and City");
    }

}
