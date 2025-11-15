package com.pluralsight.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //  Create a list of 10 people
        List<Person> people = new ArrayList<>();
        people.add(new Person("Olivia", "Smith", 25));
        people.add(new Person("Liam", "Johnson", 31));
        people.add(new Person("Emma", "Brown", 19));
        people.add(new Person("Noah", "Davis", 45));
        people.add(new Person("Ava", "Miller", 37));
        people.add(new Person("Sophia", "Wilson", 22));
        people.add(new Person("James", "Moore", 28));
        people.add(new Person("Isabella", "Taylor", 40));
        people.add(new Person("Lucas", "Anderson", 33));
        people.add(new Person("Mia", "Thomas", 26));

        //  Ask for name to search
        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine().trim().toLowerCase();

        // Create a list to store matches
        List<Person> matches = new ArrayList<>();

        // Use a traditional for loop
        for (int i = 0; i < people.size(); i++) {
            Person p = people.get(i);
            if (p.getFirstName().toLowerCase().equals(searchName)
                    || p.getLastName().toLowerCase().equals(searchName)) {
                matches.add(p);
            }
        }

        // Display the matches
        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        } else {
            System.out.println("\nMatches found:");
            for (int i = 0; i < matches.size(); i++) {
                System.out.println(matches.get(i));
            }
        }

        // Calculate average, oldest, and youngest age
        int totalAge = 0;
        int oldest = Integer.MIN_VALUE;
        int youngest = Integer.MAX_VALUE;

        for (int i = 0; i < people.size(); i++) {
            int age = people.get(i).getAge();
            totalAge += age;

            if (age > oldest) oldest = age;
            if (age < youngest) youngest = age;
        }

        double averageAge = (double) totalAge / people.size();

        System.out.println("\nAverage age: " + averageAge);
        System.out.println("Oldest person age: " + oldest);
        System.out.println("Youngest person age: " + youngest);

        scanner.close();
    }
}
