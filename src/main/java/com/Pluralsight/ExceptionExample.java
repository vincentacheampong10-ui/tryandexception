package com.Pluralsight;

public class ExceptionExample {
    public static void main(String[] args) {
        String[ ]students= {"Mario","Malika","Vincent","Nam"};

        try {
            System.out.println(students[8]);
        } catch (Exception exception) {
            System.out.println("Only up to 3");
///           exception.printStackTrace(); used to print out all the errors in Java.
        }

    }
}
