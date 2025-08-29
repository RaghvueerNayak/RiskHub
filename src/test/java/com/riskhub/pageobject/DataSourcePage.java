package com.riskhub.pageobject;

import com.github.javafaker.Faker;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import java.nio.file.Paths;
import com.github.javafaker.Faker;

public class DataSourcePage {

    Faker faker = new Faker();
    //Object Repository Source Information
    Page page;
    //Source information functionality locators
    private final Locator DataSourceNameInput;
    private final Locator DataSourceNotes;
    private final Locator CellRangeselect;
    //div[@id=':rcf:']
    private final String ConnectorCatagory = "//div[@id=':ra7:']";
    private final String ConnectorCatagory_option = "div[id=':rbd:']";

    private final String ConnectorType = "//div[@id=':rcj:']";
    private final String ConnectorType_option = "div[id=':reb:']";

    private String uploadInput = "//label[@aria-label='Upload File']//*[name()='svg']";
    private String uploadedFilePath = "//input[@id=':rfj:']";
    private final String sheetname = "//div[@id=':rkt:']";
    private final String FirstRowisheader = "//input[@name='header']";
    private final String SpcCellRange = "//input[@name='excelUseSpecificRange']";
    private String LoadCloumns_Button = "//button[normalize-space()='Load Columns']";



    //constructor
    public DataSourcePage(Page page){
        this.page =page;
//input[@id=':ra1:']   //input[@id=':r97:']
        this.DataSourceNameInput = page.locator("//input[@id=':ra5:']");
        this.DataSourceNotes = page.locator("//textarea[@id=':rfh:']");
        this.CellRangeselect = page.locator("//input[@id=':rq7:']");
    }


    //page action for Source Information
    public void getDataSourceNameClick_tab(String DSname) {
        this.DataSourceNameInput.click();
        this.DataSourceNameInput.fill(DSname);
        //page.keyboard().press("Tab");

    }
    public void getconectorcategory_tab(String Catlabel) {
        page.locator(ConnectorCatagory).click();
        page.getByText(Catlabel).click();

    }

    public void getconectortype_tab(String typelabel) {
        page.locator(ConnectorType).click();
        page.getByText(typelabel).click();

    }

    public void getNoteClick_tab(String notes) {
        this.DataSourceNotes.click();
        this.DataSourceNotes.fill(notes);


    }

    // Upload a excel file
    public void uploadFile(String filePath) {

        FileChooser fileChooser = page.waitForFileChooser(()->{
            page.locator(uploadInput).click();

    });

        fileChooser.setFiles(Paths.get(filePath));

    }

    // Get uploaded file confirmation text
    public String getUploadedFilePath() {
        return page.locator(uploadedFilePath).innerText();
    }

    public void getsheetname_tab(String sheetlabel) {
        page.locator(sheetname).click();
        page.getByText(sheetlabel).click();

    }

    public void getfirstrowheader_tab() {
        page.locator(FirstRowisheader).click();


    }

    public void getSpeCellRange_tab(String Cellrangesel) {
        page.locator(SpcCellRange).click();
        this.CellRangeselect.fill(Cellrangesel);

    }
    public void getloadcolumn_tab() {
        page.locator(LoadCloumns_Button).click();


    }

    //Object Repository Columns Configuration
    //Source information functionality locators

    private String ColumnsConfiguration_tab = "//button[@id='ds-tab-1']";



    //page action for Columns Configuration

    public void ColumnsConfigurationClick_tab() {
        page.locator(ColumnsConfiguration_tab).click();


    }

    //Object Repository Storage
    //Storage functionality locators

    private String Storage_tab = "//button[@id='ds-tab-2']";
    private final String StoreThisLevelLocal = "//input[@name='useLocalStorage']";
    private final String SaveDataSoure = "//*[name()='path' and contains(@d,'M17 3H5c-1')]";

    //page action for Columns Configuration

    public void StorageClick_tab() {
        page.locator(Storage_tab).click();

    }

    public void StoreThisLevelLocal_tab() {
        page.locator(StoreThisLevelLocal).click();

    }

    public void SaveDataSource_tab() {
        page.locator(SaveDataSoure).click();

    }







}
