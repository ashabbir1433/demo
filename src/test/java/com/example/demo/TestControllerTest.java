package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestControllerTest {
    @Test
    void testGetMethodName() {
        TestController controller = new TestController();
        String result = controller.getMethodName();
        assertEquals("hello", result);
    }

    @Test
    void testTestMethod() {
        TestController controller = new TestController();
        // No assertion, just ensure no exception
        controller.test();
    }
}
