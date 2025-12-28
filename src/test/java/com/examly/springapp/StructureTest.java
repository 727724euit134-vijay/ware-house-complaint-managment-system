package com.examly.springapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import java.io.File;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class StructureTest {
    
    @Test
    public void testControllerDirectoryExists() {
        File controllerDir = new File("src/main/java/com/examly/springapp/controller");
        assertTrue(controllerDir.exists() && controllerDir.isDirectory());
    }
}