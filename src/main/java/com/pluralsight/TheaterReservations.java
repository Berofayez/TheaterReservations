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
        String reservation = numberOfTicket + " ticket reserved for " + localDate + " under Johnson," + name;
        return reservation;
    }
}
