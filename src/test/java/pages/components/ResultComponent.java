package pages.components;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class ResultComponent {
    public String checkResult(String key) {
        return $("#resultBody").$(byText(key)).sibling(0).getText();
    }
}
