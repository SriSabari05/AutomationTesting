package com.demoqa.tests;

import com.demoqa.pages.TextBoxPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DemoQATest {

    private WebDriver driver;
    private TextBoxPage textBoxPage;

    @BeforeAll
    public void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        // options.addArguments("--headless"); // Uncomment if running in CI
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
        textBoxPage = new TextBoxPage(driver);
    }

    @Test
    @DisplayName("Verify Text Box Submission")
    public void testTextBoxSubmission() {
        String name = "Almoust Gudboy";
        String email = "gudboy@example.com";
        String currentAddress = "123 Port Street";
        String permanentAddress = "456 Folio Avenue";

        textBoxPage.fillForm(name, email, currentAddress, permanentAddress);
        textBoxPage.clickSubmit();

        // Verify output
        String outputName = textBoxPage.getOutputName();
        String outputEmail = textBoxPage.getOutputEmail();

        assertTrue(outputName.contains(name), "Name mismatch in output!");
        assertTrue(outputEmail.contains(email), "Email mismatch in output!");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
 
