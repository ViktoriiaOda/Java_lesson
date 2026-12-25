package pages.components;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ResultComponent {
    public void checkResult(String key, String expectedValue) {
        $("#resultBody").$(byText(key)).sibling(0).shouldHave(text(expectedValue));
    }
}
