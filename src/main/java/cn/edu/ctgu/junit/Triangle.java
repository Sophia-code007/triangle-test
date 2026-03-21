package cn.edu.ctgu.junit;

public class Triangle {
    public String classify(int a, int b, int c) {
        // 1. 输入范围校验：1-100
        if (a < 1 || a > 100 || b < 1 || b > 100 || c < 1 || c > 100) {
            return "输入错误";
        }
        // 2. 三角形合法性校验：任意两边之和必须严格大于第三边
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "非三角形";
        }
        // 3. 等边三角形（优先判断）
        if (a == b && b == c) {
            return "等边三角形";
        }
        // 4. 等腰三角形
        if (a == b || a == c || b == c) {
            return "等腰三角形";
        }
        // 5. 一般三角形（三边都不等）
        return "一般三角形";
    }
}