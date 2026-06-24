package org.example;

import org.junit.Test;
import org.junit.Assert;

public class Apptest {
    @Test
    public void testAdd(){
        App app=new App();
        int result=app.Add(2,3);
        System.out.println("Running test:2 + 3=" +result);
        Assert.assertEquals(5,result);
    }
}
