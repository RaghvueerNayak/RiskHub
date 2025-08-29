package com.riskhub.testcases;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.riskhub.pageobject.DataSourcePage;
import com.riskhub.pageobject.Login;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.apache.logging.log4j.*;

import static io.qameta.allure.SeverityLevel.CRITICAL;


public class CreateDataSource_Extension extends BaseTest{

    DataSourcePage uploadDownloadPage;
    Login loginpage;

    @Test (priority = 3)
    @Description("Verify mandetory fileds error messages into application using Source Information tab   ")
    @Severity(CRITICAL)
    @Owner("Raghuveer Nayak")
    @Link(name = "Website", url = "http://localhost:3000/dataSource")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
    // behavior-based hierarchy
    @Epic("RiskHub Web Interface ")
    @Feature(" mandetory fileds error messages into application using Source Information tab  ")
    @Story("Mandatory messages")

    public void Mandetoryfileds_errormesages_DataSourcename()  {
        // Source Information //
        Logger log = LogManager.getLogger("RiskHub");
        uploadDownloadPage = new DataSourcePage(page);
        DataSourcePage datasourcepage = new DataSourcePage(page);
        DataSourcePage uploadPage = new DataSourcePage(page);

        loginpage = new Login(page);
        Login login = new Login(page);
        Login loginpage = new Login(page);

        String Email = String.valueOf(properties.getProperty("email"));
        loginpage.getUsername_tab(Email);
        //loginpage.getUsername_tab("raghuveer@thecesgroup.com");
        String Password = String.valueOf(properties.getProperty("password"));
        loginpage.getPassword_tab(Password);
        //loginpage.getPassword_tab("thecesgroup@1234");

        loginpage.getContinue_tab();
        homepage.getdatasoureclick();
        homepage.getdatasoureaddclick();
        datasourcepage.SaveDataSource_tab();

        // Mandatory message for  Data source name message
        Locator DataSoureNameLocator = page.getByText("Data Source Name is required");
        DataSoureNameLocator.waitFor();
        PlaywrightAssertions.assertThat(DataSoureNameLocator).isVisible();


        // Mandatory message for  category category message
        Locator ConnectorCategoryLocator = page.getByText("Category is required");
        ConnectorCategoryLocator.waitFor();
        PlaywrightAssertions.assertThat(ConnectorCategoryLocator).isVisible();

        datasourcepage.getDataSourceNameClick_tab("gopala4");
        datasourcepage.getconectorcategory_tab("File");

        datasourcepage.SaveDataSource_tab();

        // Mandatory message for category type message
        Locator ConnectortypeLocator = page.getByText("Connector Type is required");
        ConnectortypeLocator.waitFor();
        PlaywrightAssertions.assertThat(ConnectortypeLocator).isVisible();

        datasourcepage.getconectortype_tab("Excel");

        datasourcepage.SaveDataSource_tab();

        // Mandatory message for File path message
        Locator FilepathLocator = page.getByText("File Path is required");
        FilepathLocator.waitFor();
        PlaywrightAssertions.assertThat(FilepathLocator).isVisible();

        String filePath = System.getProperty("user.dir") + "/testdata/Rishhubdata.xlsx";
        datasourcepage.uploadFile(filePath);
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("File selected:");
        log.info("ADD-027:File Uploaded successfully with assertion");
        datasourcepage.getsheetname_tab("Sheet2");
        datasourcepage.getSpeCellRange_tab("A3:C6");
        datasourcepage.getloadcolumn_tab();

        // Duplicate Data source name message
        Locator DuplicateLocator = page.getByText("This name already exists. Please use a unique name.");
        DuplicateLocator.waitFor();
        PlaywrightAssertions.assertThat(DuplicateLocator).isVisible();

        log.info("ADD-027:Duplicate Data source name with assertion");
        log.info("ADD-027(Completed): mandetory fileds error messages into application using Source Information tab with assertion");
        System.out.println("ADD-027(Completed): mandetory fileds error messages into application using Source Information tab  ");


    }


    @Test (priority = 2)
    @Description("Verify Duplicate Data Source Name")
    @Severity(CRITICAL)
    @Owner("Raghuveer Nayak")
    @Link(name = "Website", url = "http://localhost:3000/dataSource")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
    // behavior-based hierarchy
    @Epic("RiskHub Web Interface ")
    @Feature("Create data source features")
    @Story("Extension- Duplicate Data Source Name")

    public void Duplicate_DataSourcename()  {
        // Source Information //
        Logger log = LogManager.getLogger("RiskHub");
        uploadDownloadPage = new DataSourcePage(page);
        DataSourcePage datasourcepage = new DataSourcePage(page);
        DataSourcePage uploadPage = new DataSourcePage(page);

        loginpage = new Login(page);
        Login login = new Login(page);
        Login loginpage = new Login(page);

        String Email = String.valueOf(properties.getProperty("email"));
        loginpage.getUsername_tab(Email);
        //loginpage.getUsername_tab("raghuveer@thecesgroup.com");
        String Password = String.valueOf(properties.getProperty("password"));
        loginpage.getPassword_tab(Password);
        //loginpage.getPassword_tab("thecesgroup@1234");

        loginpage.getContinue_tab();
        homepage.getdatasoureclick();


        homepage.getdatasoureaddclick();
        datasourcepage.getDataSourceNameClick_tab("gopala4");

        datasourcepage.getconectorcategory_tab("File");
        datasourcepage.getconectortype_tab("Excel");
        datasourcepage.getNoteClick_tab("Notes for Risk hub");

        String filePath = System.getProperty("user.dir") + "/testdata/Rishhubdata.xlsx";
        datasourcepage.uploadFile(filePath);
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("File selected:");
        log.info("ADD-035:File Uploaded successfully with assertion");
        datasourcepage.getsheetname_tab("Sheet2");
        datasourcepage.getSpeCellRange_tab("A3:C6");
        datasourcepage.getloadcolumn_tab();

        // Duplicate Data source name message
        Locator myLocator = page.getByText("This name already exists. Please use a unique name.");
        myLocator.waitFor();
        PlaywrightAssertions.assertThat(myLocator).isVisible();

        log.info("ADD-035(Completed):Duplicate Data source name with assertion");
        System.out.println("ADD-035(Completed):Duplicate Data source name with assertion ");


    }




    @Test (priority = 1)
    @Description("Verify Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range))With First Row is Header/With Use Specific Cell Range")
    @Severity(CRITICAL)
    @Owner("Raghuveer Nayak")
    @Link(name = "Website", url = "http://localhost:3000/dataSource")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
    // behavior-based hierarchy
    @Epic("RiskHub Web Interface ")
    @Feature("Create data source features")
    @Story("Extension- Without Name/Table Range/With First Row is Header/With Use Specific Cell Range")

    public void CreateDataSource_extension_WONameTableRange_WFirstRow_SpeCellRange()  {
        // Source Information //
        Logger log = LogManager.getLogger("RiskHub");
        uploadDownloadPage = new DataSourcePage(page);
        DataSourcePage datasourcepage = new DataSourcePage(page);
        DataSourcePage uploadPage = new DataSourcePage(page);

        loginpage = new Login(page);
        Login login = new Login(page);
        Login loginpage = new Login(page);

        String Email = String.valueOf(properties.getProperty("email"));
        loginpage.getUsername_tab(Email);
        //loginpage.getUsername_tab("raghuveer@thecesgroup.com");
        String Password = String.valueOf(properties.getProperty("password"));
        loginpage.getPassword_tab(Password);
        //loginpage.getPassword_tab("thecesgroup@1234");


        loginpage.getContinue_tab();
        homepage.getdatasoureclick();


        homepage.getdatasoureaddclick();
        datasourcepage.getDataSourceNameClick_tab("gopala4");

        datasourcepage.getconectorcategory_tab("File");
        datasourcepage.getconectortype_tab("Excel");
        datasourcepage.getNoteClick_tab("Notes for Risk hub");

        String filePath = System.getProperty("user.dir") + "/testdata/Rishhubdata.xlsx";
        datasourcepage.uploadFile(filePath);
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("File selected:");
        log.info("ADD-023:File Uploaded successfully with assertion ");
        datasourcepage.getsheetname_tab("Sheet2");
        datasourcepage.getSpeCellRange_tab("A3:C6");

        datasourcepage.getloadcolumn_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("Columns loaded successfully!");
        log.info("ADD-023:Columns Uploaded to Columns configuration with assertion");
        log.info("ADD-023(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range");
        System.out.println("ADD-023(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range ");

        //Columns Configuration
        datasourcepage.ColumnsConfigurationClick_tab();

        //Storage
        datasourcepage.StorageClick_tab();
        datasourcepage.StoreThisLevelLocal_tab();
        datasourcepage.SaveDataSource_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("Data source added successfully!");

    }



    @Test (priority = 4)
    @Description("Verify Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range))")
    @Severity(CRITICAL)
    @Owner("Raghuveer Nayak")
    @Link(name = "Website", url = "http://localhost:3000/dataSource")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
    // behavior-based hierarchy
    @Epic("RiskHub Web Interface ")
    @Feature("Create data source features")
    @Story("Extension- Without Name/Table Range")

public void CreateDataSource_extension_WONameTableRange()  {
        // Source Information //
        Logger log = LogManager.getLogger("RiskHub");
        uploadDownloadPage = new DataSourcePage(page);
        DataSourcePage datasourcepage = new DataSourcePage(page);
        DataSourcePage uploadPage = new DataSourcePage(page);

        loginpage = new Login(page);
        Login login = new Login(page);
        Login loginpage = new Login(page);

        String Email = String.valueOf(properties.getProperty("email"));
        loginpage.getUsername_tab(Email);
        //loginpage.getUsername_tab("raghuveer@thecesgroup.com");
        String Password = String.valueOf(properties.getProperty("password"));
        loginpage.getPassword_tab(Password);
        //loginpage.getPassword_tab("thecesgroup@1234");

        loginpage.getContinue_tab();

        homepage.getdatasoureclick();
        homepage.getdatasoureaddclick();
        datasourcepage.getDataSourceNameClick_tab("gopala3");

        datasourcepage.getconectorcategory_tab("File");
        datasourcepage.getconectortype_tab("Excel");
        datasourcepage.getNoteClick_tab("Notes for Risk hub");

        String filePath = System.getProperty("user.dir") + "/testdata/Rishhubdata.xlsx";
        datasourcepage.uploadFile(filePath);
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("File selected:");
        log.info("ADD-023:File Uploaded successfully with assertion");
        datasourcepage.getsheetname_tab("Sheet2");
        datasourcepage.getloadcolumn_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("Columns loaded successfully!");
        log.info("ADD-023:Columns Uploaded to Columns configuration with assertion");
        log.info("ADD-023(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range");
        System.out.println("ADD-023(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range ");

        //Columns Configuration
        datasourcepage.ColumnsConfigurationClick_tab();

        //Storage
        datasourcepage.StorageClick_tab();
        datasourcepage.StoreThisLevelLocal_tab();
        datasourcepage.SaveDataSource_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("Data source added successfully!");


    }
    @Test (priority = 5)
    @Description("Verify Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range/without First Row is Header)")
    @Severity(CRITICAL)
    @Owner("Raghuveer Nayak")
    @Link(name = "Website", url = "http://localhost:3000/dataSource")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
    // behavior-based hierarchy
    @Epic("RiskHub Web Interface ")
    @Feature("Create data source features")
    @Story("Extension- Without Name/Table Range/without First Row is Header")
    public void CreateDataSource_extension_WONameTableRange_WOFR()  {
        // Source Information //
        Logger log = LogManager.getLogger("RiskHub");
        uploadDownloadPage = new DataSourcePage(page);
        DataSourcePage datasourcepage = new DataSourcePage(page);
        DataSourcePage uploadPage = new DataSourcePage(page);
        loginpage = new Login(page);
        Login login = new Login(page);
        Login loginpage = new Login(page);

        String Email = String.valueOf(properties.getProperty("email"));
        loginpage.getUsername_tab(Email);
        //loginpage.getUsername_tab("raghuveer@thecesgroup.com");
        String Password = String.valueOf(properties.getProperty("password"));
        loginpage.getPassword_tab(Password);
        //loginpage.getPassword_tab("thecesgroup@1234");

        loginpage.getContinue_tab();
        homepage.getdatasoureclick();
        homepage.getdatasoureaddclick();
        datasourcepage.getDataSourceNameClick_tab("gopala1");

        datasourcepage.getconectorcategory_tab("File");
        datasourcepage.getconectortype_tab("Excel");
        datasourcepage.getNoteClick_tab("Notes for Risk hub");

        String filePath = System.getProperty("user.dir") + "/testdata/Rishhubdata.xlsx";
        datasourcepage.uploadFile(filePath);
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("File selected:");
        log.info("ADD-024:File Uploaded successfully with assertion");
        datasourcepage.getsheetname_tab("Sheet2");
        datasourcepage.getfirstrowheader_tab();
        datasourcepage.getloadcolumn_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("Columns loaded successfully!");
        log.info("ADD-024:Columns Uploaded to Columns configuration with assertion");
        log.info("ADD-024(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range/without First Row is Header)");
        System.out.println("ADD-024(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range/without First Row is Header) ");

        //Columns Configuration
        datasourcepage.ColumnsConfigurationClick_tab();

        //Storage
        datasourcepage.StorageClick_tab();
        datasourcepage.StoreThisLevelLocal_tab();
        datasourcepage.SaveDataSource_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message']")).containsText("columns: columnname: Column name must be in snake_case:");
    }



    @Test (priority = 6)
    @Description("Verify Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range/With First Row is Header/With Use Specific Cell Range))")
    @Severity(CRITICAL)
    @Owner("Raghuveer Nayak")
    @Link(name = "Website", url = "http://localhost:3000/dataSource")
    @Issue("AUTH-123")
    @TmsLink("TMS-456")
    // behavior-based hierarchy
    @Epic("RiskHub Web Interface ")
    @Feature("Create data source features")
    @Story("(Extension- Without Name/Table Range/With First Row is Header/With Use Specific Cell Range")
    public void CreateDataSource_extension_WONameTableRange_WOFR_WSPCR()  {

        // Source Information //
        Logger log = LogManager.getLogger("RiskHub");
        uploadDownloadPage = new DataSourcePage(page);
        DataSourcePage datasourcepage = new DataSourcePage(page);
        DataSourcePage uploadPage = new DataSourcePage(page);
        loginpage = new Login(page);
        Login login = new Login(page);
        Login loginpage = new Login(page);

        String Email = String.valueOf(properties.getProperty("email"));
        loginpage.getUsername_tab(Email);
        //loginpage.getUsername_tab("raghuveer@thecesgroup.com");
        String Password = String.valueOf(properties.getProperty("password"));
        loginpage.getPassword_tab(Password);
        //loginpage.getPassword_tab("thecesgroup@1234");

        loginpage.getContinue_tab();
        homepage.getdatasoureclick();
        homepage.getdatasoureaddclick();
        datasourcepage.getDataSourceNameClick_tab("gopala");

        datasourcepage.getconectorcategory_tab("File");
        datasourcepage.getconectortype_tab("Excel");
        datasourcepage.getNoteClick_tab("Notes for Risk hub");

        String filePath = System.getProperty("user.dir") + "/testdata/Rishhubdata.xlsx";
        datasourcepage.uploadFile(filePath);
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("File selected:");
        log.info("ADD-025:File Uploaded successfully with assertion");
        datasourcepage.getsheetname_tab("Sheet2");
        datasourcepage.getfirstrowheader_tab();
        datasourcepage.getSpeCellRange_tab("A3:C6");
        datasourcepage.getloadcolumn_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message'] ")).containsText("Columns loaded successfully!");
        log.info("ADD-025:Columns Uploaded to Columns configuration with assertion");
        log.info("ADD-025(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range/With First Row is Header/With Use Specific Cell Range))");
        System.out.println("ADD-025(Completed):Create New Data Source into application using Source Information tab(Extension- Without Name/Table Range/With First Row is Header/With Use Specific Cell Range)) ");

        //Columns Configuration
        datasourcepage.ColumnsConfigurationClick_tab();

        //Storage
        datasourcepage.StorageClick_tab();
        datasourcepage.StoreThisLevelLocal_tab();
        datasourcepage.SaveDataSource_tab();
        PlaywrightAssertions.assertThat(page.locator("//div[@class='MuiAlert-message css-zioonp-MuiAlert-message']")).containsText("columns: columnname: Column name must be in snake_case:");

    }

}
