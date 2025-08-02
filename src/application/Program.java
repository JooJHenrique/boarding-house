package application;

import entities.Rent;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rent[] rooms = new Rent[10];

        System.out.println("===========Welcome To Hearthstone Rooms!!===========");
        System.out.print("How many rooms will be rented? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nRent #" + i + ":");
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.next();
            System.out.print("Availeble rooms: ");
            for (int j = 1; j < rooms.length; j++) {
                if (rooms[j] == null) {
                    System.out.printf("#%d. ", j);
                }
            }
            System.out.print("Choose a room: ");
            int roomNumber;
            while (true) {
                try {
                    roomNumber = sc.nextInt();
                    if (roomNumber < 0 || roomNumber >= rooms.length || rooms[roomNumber] != null) {
                        System.out.println("Invalid or occupied room. Try again.");
                    }
                    else {
                        break;
                    }
                } catch (Exception e) {
                    System.out.println("Please enter a valid number.");
                }
            }
            rooms[roomNumber] = new Rent(name, email);
        }

        System.out.println("\nBusy rooms:");
        for (int i = 0; i < 10; i++) {
            if (rooms[i] != null) {
                System.out.println(i + ": " + rooms[i]);
            }
        }
        System.out.println("=======================================================");
        sc.close();
    }
}