package com.ucsc.automation.basictestngannotations;

import org.testng.annotations.Test;

public class PriorityAttributeTest {

    @Test
    public void getURLInBrowser(){
        System.out.println("getURLInBrowser");
    }

    @Test(priority = 1)
    public void login(){
        System.out.println("login");
    }

    @Test(priority = 2)
    public void navigateToTheItemsPage(){
        System.out.println("navigateToTheItemsPage");
    }

    @Test(priority = 3)
    public void addItemsToTheCart(){
        System.out.println("addItemsToTheCart");
    }

    @Test(priority = 4)
    public void checkout(){
        System.out.println("checkout");
    }

}
