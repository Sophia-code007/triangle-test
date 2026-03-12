package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 三角形测试用例
 */
class TriangleTest {
    // 初始化要测试的Triangle对象
    private final Triangle triangle = new Triangle();

    @Test
    @DisplayName("输入错误-边长小于1")
    void parameters_error_test1() {
        String type = triangle.classify(0, 4, 5);
        assertEquals("输入错误", type);
    }

    @Test
    @DisplayName("输入错误-边长大于100")
    void parameters_error_test2() {
        String type = triangle.classify(101, 2, 3);
        assertEquals("输入错误", type);
    }

    @Test
    @DisplayName("非三角形-两边之和小于第三边")
    void not_triangle_test1() {
        String type = triangle.classify(1, 1, 3);
        assertEquals("非三角形", type);
    }

    @Test
    @DisplayName("非三角形-两边之和等于第三边")
    void not_triangle_test2() {
        String type = triangle.classify(1, 2, 3);
        assertEquals("非三角形", type);
    }

    @Test
    @DisplayName("等边三角形")
    void equilateral_triangle_test() {
        String type = triangle.classify(5, 5, 5);
        assertEquals("等边三角形", type);
    }

    @Test
    @DisplayName("等腰三角形")
    void isosceles_triangle_test() {
        String type = triangle.classify(3, 3, 4);
        assertEquals("等腰三角形", type);
    }

    @Test
    @DisplayName("不等边三角形")
    void scalene_triangle_test() {
        String type = triangle.classify(3, 4, 6);
        assertEquals("不等边三角形", type);
    }
}