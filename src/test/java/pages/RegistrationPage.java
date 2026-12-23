package pages;

import com.codeborne.selenide.SelenideElement;
import pages.components.CalendarComponent;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationPage {
    CalendarComponent calendar = new CalendarComponent();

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
    private SelenideElement resultBody = $("#resultBody");
    private SelenideElement resultName = resultBody.$(byText("Student Name")).sibling(0);
    private SelenideElement resultEmail = resultBody.$(byText("Student Email")).sibling(0);
    private SelenideElement resultGender = resultBody.$(byText("Gender")).sibling(0);
    private SelenideElement resultMobile = resultBody.$(byText("Mobile")).sibling(0);
    private SelenideElement resultBirth = resultBody.$(byText("Date of Birth")).sibling(0);
    private SelenideElement resultSubjects = resultBody.$(byText("Subjects")).sibling(0);
    private SelenideElement resultHobbies = resultBody.$(byText("Hobbies")).sibling(0);
    private SelenideElement resultPicture = resultBody.$(byText("Picture")).sibling(0);
    private SelenideElement resultAddress = resultBody.$(byText("Address")).sibling(0);
    private SelenideElement resultStateCity = resultBody.$(byText("State and City")).sibling(0);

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
        return resultName.getText();
    }

    public String resultEmail() {
        return resultEmail.getText();
    }

    public String resultGender() {
        return resultGender.getText();
    }

    public String resultMobile() {
        return resultMobile.getText();
    }

    public String resultBirth() {
        return resultBirth.getText();
    }

    public String resultSubjects() {
        return resultSubjects.getText();
    }

    public String resultHobbies() {
        return resultHobbies.getText();
    }

    public String resultPicture() {
        return resultPicture.getText();
    }

    public String resultAddress() {
        return resultAddress.getText();
    }

    public String resultStateCity() {
        return resultStateCity.getText();
    }

}
