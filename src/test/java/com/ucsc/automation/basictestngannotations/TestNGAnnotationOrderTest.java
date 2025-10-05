package com.ucsc.automation.basictestngannotations;

import org.testng.annotations.*;

public class TestNGAnnotationOrderTest {

    @BeforeMethod
    public void myBeforeMethod(){
        System.out.println("My before method...");
    }

    @AfterMethod
    public void myAfterMethod(){
        System.out.println("My after method...");
    }

    @BeforeClass
    public void myBeforeClass(){
        System.out.println("My before class...");
    }

    @AfterClass
    public void myAfterClass(){
        System.out.println("My after class...");
    }

    @BeforeTest
    public void myBeforeTest(){
        System.out.println("My before test...");
    }

    @AfterTest
    public void myAfterTest(){
        System.out.println("My after test...");
    }

    @BeforeSuite
    public void myBeforeSuite(){
        System.out.println("My before suite...");
    }

    @AfterSuite
    public void myAfterSuite(){
        System.out.println("My after suite...");
    }

    @Test
    public void myFirstTest(){
        System.out.println("My first test...");
    }

//    @Test
//    public void mySecondTest(){
//        System.out.println("My second test...");
//    }
}
