package org.example;

public class Main {
    private static String name = "test";
    public static void main(String[] args) {
        String a = null; // 将导致空指针风险
        int UnusedVar = 123; // 未使用变量（命名也不规范）

        if (a.equals("hello")) { // NPE 风险
            System.out.println("Hello");
        }

        // 重复字面量问题
        String s1 = "Repeat";
        String s2 = "Repeat";

        longMethod();
    }

    public static void longMethod() {
        int sum = 0;
        for (int i = 0; i < 50; i++) {
            sum += i;  // 逻辑简单但方法过长（PMD会报）
        }
        System.out.println(sum);
    }
}