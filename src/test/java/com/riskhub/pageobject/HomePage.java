package com.riskhub.pageobject;

import com.microsoft.playwright.Page;

public class HomePage {


//Object Repository
    private Page page;
    //Register functionality
    private String Data_source_click =  "//nav[@aria-label='Desktop']//span[@class='MuiTypography-root MuiTypography-body1 MuiListItemText-primary css-168lz7n-MuiTypography-root'][normalize-space()='Data Source']";
    private String Data_source_add = "//button[@aria-label='Add']//*[name()='svg']";
    private String Data_source_edit = "//button[@aria-label='Edit']//*[name()='svg']";
    private String Data_source_delete = "//*[name()='path' and contains(@d,'M6 19c0 1.')]";
    private String Data_source_copyfrom = "//*[name()='path' and contains(@d,'M16 1H4c-1')]";

    private String homepage_title = "//h6[@class='MuiTypography-root MuiTypography-h6 css-yzey40-MuiTypography-root']";
    private String add_title = "//h5[@class='MuiTypography-root MuiTypography-h6 css-yzey40-MuiTypography-root']";

    //h6[@class='MuiTypography-root MuiTypography-h6 css-yzey40-MuiTypography-root']
    //constructor
    public HomePage(Page page){
        this.page =page;
    }

    //page action
    public String getHomePageTitle(){
        return page.title();

    }

    public String getHomePageUrl() {
        return page.url();

    }
    public void getdatasoureclick(){
        page.click(Data_source_click);
        //return page.textContent(homepage_title);

    }

    public void getdatasoureaddclick(){
            page.click(Data_source_add);
            //return page.textContent(add_title);

    }

}
