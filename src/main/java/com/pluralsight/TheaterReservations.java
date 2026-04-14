package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TheaterReservations {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter;
        formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        System.out.print("Please enter your name: ");
        String name = scanner.nextLine().trim();

        System.out.print("What date will you be coming (MM/dd/yyyy): ");
        String date = scanner.nextLine().trim();

        LocalDate reservationDate = LocalDate.parse(date, formatter);

        System.out.print("How many tickets would you like? ");
        int numberOfTickets = scanner.nextInt();

        String reservation = createReservation(name, reservationDate, numberOfTickets);
        System.out.println(reservation);




    }
    static String createReservation(String name, LocalDate localDate,  int numberOfTicket){

        int indexOfSpace = name.indexOf(" ");
        String firstName = name.substring(0, indexOfSpace);
        String lastName = name.substring(indexOfSpace + 1, name.length());

        String reservation;
        if (numberOfTicket == 1){
             reservation = numberOfTicket + " ticket reserved for " + localDate + " under " + lastName + ", " + firstName;
        } else {
             reservation = numberOfTicket + " tickets reserved for " + localDate + " under " + lastName + ", " + firstName;
        }

        return reservation;
    }
}
