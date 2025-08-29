package com.riskhub.testcases;

import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.riskhub.pageobject.DataSourcePage;
import com.riskhub.pageobject.Login;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import static io.qameta.allure.SeverityLevel.CRITICAL;

public class LoginTest extends BaseTest{


    Login loginpage;

    @Test(priority = 4)
    @Description("Verify Login using valid Username and valid password")
    @Severity(CRITICAL)
    @Owner("Raghuveer Nayak")
    @Link(name = "Website", url = "http://localhost:3000/dataSource")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
    // behavior-based hierarchy
    @Epic("RiskHub Web Interface ")
    @Feature("Login features")
    @Story("Login using valid Username and valid password")

    public void CreateDataSource_Login()  {
        // Login Information //
        Logger log = LogManager.getLogger("Login");
        loginpage = new Login(page);
        Login login = new Login(page);
        Login loginpage = new Login(page);

        //loginpage.getUsername_tab("raghuveer@thecesgroup.com");
        loginpage.getUsername_tab(properties.getProperty("email"));
        //loginpage.getPassword_tab("thecesgroup@1234");
        loginpage.getUsername_tab(properties.getProperty("password"));
        loginpage.getContinue_tab();
        homepage.getdatasoureclick();
        log.info("Login Successfully done");
        System.out.println("Login 001-:Login using valid Username and valid password ");


    }

}
