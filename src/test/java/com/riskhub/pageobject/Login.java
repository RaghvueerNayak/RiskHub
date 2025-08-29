package com.riskhub.pageobject;

import com.github.javafaker.Faker;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import java.nio.file.Paths;
import com.github.javafaker.Faker;


public class Login {

    Page page;
    //Source information functionality locators
    private final Locator Username;
    private final Locator Password;


    private String Continue_Button = "//button[@name='action']";
    //constructor
    public Login(Page page){
        this.page =page;

        this.Username = page.locator("//input[@id='username']");
        this.Password = page.locator("//input[@id='password']");

    }

    //page action for Login
    public void getUsername_tab(String Uname) {
        this.Username.click();
        this.Username.fill(Uname);

    }

    public void getPassword_tab(String Password) {
        this.Password.click();
        this.Password.fill(Password);

    }

    public void getContinue_tab() {
        page.locator(Continue_Button).click();

    }



}
