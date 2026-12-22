import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class OrderCardTest {

    @Test
    void shouldSubmitOrderSuccessfully() {
        open("http://localhost:9999");

        $("[data-test-id='city'] input").setValue("Казань");
        $(".menu-item").shouldBe(visible).click();

        String date = LocalDate.now().plusDays(3)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        $("[data-test-id='date'] input").doubleClick().press(Keys.BACK_SPACE);
        $("[data-test-id='date'] input").setValue(date);

        $("input[name='name']").setValue("Иван Петров");
        $("input[name='phone']").setValue("+79999999999");

        $("[data-test-id='agreement']").click();

        $("button.button_view_extra").click();

        $("[data-test-id='notification']")
                .shouldBe(visible, Duration.ofSeconds(15))
                .shouldHave(text("Успешно"));
    }
}