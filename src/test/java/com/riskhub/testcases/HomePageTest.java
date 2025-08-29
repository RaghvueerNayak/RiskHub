package com.riskhub.testcases;

import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test (priority = 1)
    public void DatasourceClicksearchheader() {
        String actualsearchheader = homepage.getHomePageTitle();
        System.out.println("Data source search header :" + actualsearchheader);
       // PlaywrightAssertions.assertThat(page.locator("//h6[@class='MuiTypography-root MuiTypography-h6 css-yzey40-MuiTypography-root']")).containsText("RiskHub");


    }

    @Test (priority = 3)
    public void DatasourceURL() {
        String actualurlsearchheader = homepage.getHomePageUrl();
        System.out.println("Data source search URL :" + actualurlsearchheader);
        //PlaywrightAssertions.assertThat(page.locator("//h6[@class='MuiTypography-root MuiTypography-h6 css-yzey40-MuiTypography-root']")).containsText("Signing up is easy!");


    }

    //@Test (priority = 2)
    //public void Datasourcadd() {
      //  String dataserach_add = homepage.getdatasoureaddclick();
        //System.out.println("Data source add process :" + dataserach_add);
        //PlaywrightAssertions.assertThat(page.locator("//h5[@class='MuiTypography-root MuiTypography-h5 MuiTypography-gutterBottom css-1jxngax-MuiTypography-root']")).containsText("Create New Data Source");
       // }



}