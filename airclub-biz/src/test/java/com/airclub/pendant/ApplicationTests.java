package com.airclub.pendant;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class ApplicationTests {

    @Value("${load.environment}")
    private String environment;

    @Test
    public void contextLoads()  {
        System.out.println("===environment:" + environment);
    }

}
