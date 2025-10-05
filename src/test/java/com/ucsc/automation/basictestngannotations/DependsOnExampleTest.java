package com.ucsc.automation.basictestngannotations;

import org.testng.annotations.Test;

public class DependsOnExampleTest {

    @Test
    public void login(){
        System.out.println("Login");
    }

    @Test(dependsOnMethods = "login")
    public void doTransaction(){
        System.out.println("Do transaction");
    }
}
