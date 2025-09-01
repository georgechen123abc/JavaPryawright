package com.example;

public class Study {
    public static int sum() {
        int total = 0;
        for  (int i = 1; i <= 100; i++) {
            total += i;

        }
        return total;
    }
    public static void main( String[] args )
    {


        System.out.println(sum());
        String str = "test";

    }
}
