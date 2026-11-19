package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxPage extends BasePage {

    @FindBy(id = "userName")
    private WebElement fullNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    // Output elements
    @FindBy(id = "name")
    private WebElement outputName;

    @FindBy(id = "email")
    private WebElement outputEmail;

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void fillForm(String name, String email, String currentAddress, String permanentAddress) {
        type(fullNameInput, name);
        type(emailInput, email);
        type(currentAddressInput, currentAddress);
        type(permanentAddressInput, permanentAddress);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public String getOutputName() {
        return getElementText(outputName);
    }

    public String getOutputEmail() {
        return getElementText(outputEmail);
    }
}
 
