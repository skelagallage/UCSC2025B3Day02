package com.ucsc.automation.basictestngannotations;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenTest {

    @Test(dataProvider = "dataProvider")
    public void studentDetails(String name, String age){
        System.out.printf("Name is : %s, age is : %s \n", name, age);
    }

    @DataProvider
    public Object[][] dataProvider(){
        return new Object[][]{
                {"Madura", "26"},
                {"Dinithi", "23"},
                {"Nuha", "23"}
        };
    }
}
