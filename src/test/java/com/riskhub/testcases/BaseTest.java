package com.riskhub.testcases;

import RiskHubFactory.PlayWrightFactory;
import com.github.javafaker.Faker;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.riskhub.pageobject.DataSourcePage;
import com.riskhub.pageobject.HomePage;
import io.qameta.allure.Allure;
import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.Attachment;
import io.qameta.allure.testng.AllureTestNg;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.ITestResult;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.DriverManager;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static java.lang.Long.BYTES;
import static java.nio.file.StandardCopyOption.*;


import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BaseTest {

    public Logger log = LogManager.getLogger(HomePageTest.class);
    PlayWrightFactory pf;
    Page page;
    HomePage homepage;
    DataSourcePage dataSourcePage;
    Properties properties;


    @BeforeClass

public void MoveUpDirectory_TestCases() throws IOException {

    //For Passed Test cases
    File sourceFolder_PTC = new File("C:\\Users\\RaghuveerNayak\\IdeaProjects\\ParamBankApplication\\Screenshots_Passed cases");
    File destinationFolder_PTC = new File("C:\\Users\\RaghuveerNayak\\IdeaProjects\\ParamBankApplication\\Backup\\PassedScreeShots");

    if (!destinationFolder_PTC.exists()) {
        destinationFolder_PTC.mkdirs();
    }

    // Check weather source exists and it is folder.
    if (sourceFolder_PTC.exists() && sourceFolder_PTC.isDirectory()) {
        // Get list of the files and iterate over them
        File[] listOfFiles = sourceFolder_PTC.listFiles();

        if (listOfFiles != null) {
            for (File child : listOfFiles) {
                // Move files to destination folder
                child.renameTo(new File(destinationFolder_PTC + "\\" + child.getName()));
            }

            // Add if you want to delete the source folder
            //sourceFolder.delete();
        }
    } else {
        System.out.println(sourceFolder_PTC + "  Folder does not exists");
    }

    //For Failed Test cases
    File sourceFolder_FTC = new File("C:\\Users\\RaghuveerNayak\\IdeaProjects\\ParamBankApplication\\Screenshots_Failed cases");
    File destinationFolder_FTC = new File("C:\\Users\\RaghuveerNayak\\IdeaProjects\\ParamBankApplication\\Backup\\FailedScreeShots");

    if (!destinationFolder_FTC.exists()) {
        destinationFolder_FTC.mkdirs();
    }

    // Check weather source exists and it is folder.
    if (sourceFolder_FTC.exists() && sourceFolder_FTC.isDirectory()) {
        // Get list of the files and iterate over them
        File[] listOfFiles = sourceFolder_FTC.listFiles();

        if (listOfFiles != null) {
            for (File child : listOfFiles) {
                // Move files to destination folder
                child.renameTo(new File(destinationFolder_FTC + "\\" + child.getName()));
            }

            // Add if you want to delete the source folder
            //sourceFolder.delete();
        }
    } else {
        System.out.println(sourceFolder_FTC + "  Folder does not exists");
    }









}


@BeforeMethod

public void setup() {

    pf = new PlayWrightFactory();
    properties = pf.inti_Prop();
    page = pf.intiBrowser(properties);
    homepage = new HomePage(page);

}

@AfterMethod





public void tearDown(ITestResult result) throws IOException {
    String log4jConfigFile = System.getProperty("user.dir")
            + File.separator + "log4j2.properties";
    PropertyConfigurator.configure(log4jConfigFile);
    String ModuleName = result.getMethod().getMethodName();
    LocalDate currentDate = LocalDate.now();
    //LocalDateTime currentDateTime = LocalDateTime.now();
    LocalTime currentTime = LocalTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HHmmss");
    String formattedTime = currentTime.format(formatter);


    // Passed test case screen shots
    if (result.getStatus() == 1) {
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("Screenshots_Passed cases/" + ModuleName + "_" + currentDate + " " + formattedTime + ".png")).setFullPage(true));
        log.info(ModuleName + "_" + "Test Cases Passed");
    }
    // Failed test case screen shots
    if (result.getStatus() == 2) {
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("Screenshots_Failed cases/" + ModuleName + "_" + currentDate + " " + formattedTime + ".png")).setFullPage(true));
        log.error(ModuleName + "_" + "Test Cases Failed" );

    }
    // Skipped test case screen shots
    if (result.getStatus() == 3) {
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("Report_Skip/" + ModuleName + "_" + currentDate + " " + formattedTime + ".png")).setFullPage(true));
        log.info(ModuleName + "_" + "Test Cases Skipped");
    }

    page.close();

    page.context().browser().close();




}
}
