package com.Pluralsight;

import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {


        String[] quotes = {"The only way to do great work is to love what you do. – Steve Jobs",
                "Success is not final, failure is not fatal: it is the courage to continue that counts. – Winston Churchill",
                "Believe you can and you're halfway there. – Theodore Roosevelt",
                "Hard work beats talent when talent doesn’t work hard. – Tim Notke",
                "Don’t watch the clock; do what it does. Keep going. – Sam Levenson",
                "The future belongs to those who prepare for it today. – Malcolm X",
                "You miss 100% of the shots you don’t take. – Wayne Gretzky",
                "It always seems impossible until it’s done. – Nelson Mandela",
                "Discipline is the bridge between goals and accomplishment. – Jim Rohn",
                "Dream big. Start small. Act now. – Robin Sharma"
        };
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number between 1 and 10: ");
        int choice = scanner.nextInt();

        if (choice >= 1 && choice <= 10) {
            System.out.println("\nYour quote:");
            System.out.println(quotes[choice - 1]);
        } else {
            System.out.println("Invalid choice. Please run the program again and choose between 1 and 10.");
        }
    }
}
