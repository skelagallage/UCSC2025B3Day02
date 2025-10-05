package com.ucsc.automation.basictestngannotations;


import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamTest {


    @Test
    @Parameters("browser")
    public void selectBrowser
            (@Optional("firefox")
             String browser){
        System.out.printf(
                "The browser name is :" +
                        " %s", browser);
    }
}
