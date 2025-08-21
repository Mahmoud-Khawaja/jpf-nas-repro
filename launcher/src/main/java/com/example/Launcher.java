package com.example;

public class Launcher {
    public static void main(String[] args) {
        try {
            Class<?> aClass = Class.forName("com.example.A");
            Class<?> bClass = Class.forName("com.example.B");

            System.out.println("Loaded classes:");
            aClass.getMethod("hello").invoke(null);
            bClass.getMethod("hello").invoke(null);
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}
