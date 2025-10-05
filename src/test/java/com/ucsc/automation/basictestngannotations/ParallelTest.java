package com.ucsc.automation.basictestngannotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ParallelTest {

    private long startTimeInMills;

    @BeforeClass
    public void getInitialTime(){
        startTimeInMills = System.currentTimeMillis();
    }

    @AfterClass
    public void getExecutionDuration(){
        System.out.println(System.currentTimeMillis() - startTimeInMills);
    }

    @Test
    public void method1() throws InterruptedException {
        for (int i=0; i<5; i++){
            Thread.sleep(5000);
            System.out.println("I'm from method 01");
        }
    }

    @Test
    public void method2() throws InterruptedException {
        for (int i=0; i<5; i++){
            Thread.sleep(3000);
            System.out.println("I'm from method 02");
        }
    }

    @Test
    public void method3() throws InterruptedException {
        for (int i=0; i<5; i++){
            Thread.sleep(1500);
            System.out.println("I'm from method 03");
        }
    }
}
