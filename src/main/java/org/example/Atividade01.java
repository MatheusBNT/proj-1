package org.example;

public class Atividade01 {
    public static void main(String[] args) {
        fizzBuzz();
    }

    public static void fizzBuzz(){
        String fizzBuzz;
        for (int i = 0; i <= 100; i++) {
            fizzBuzz = isMultiple(i);
            System.out.println(i + fizzBuzz);
        }
    }
    public static String isMultiple(int i) {
        if (i % 3 == 0 && i % 5 == 0) {
            return " Fizz Buzz";
        } else if (i % 3 == 0) {
            return " Fizz";
        } else if (i % 5 == 0) {
            return " Buzz";
        } else {
            return "";
        }
    }

}