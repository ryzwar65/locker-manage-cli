package com.anwar.locker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        App app = new App();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Parcel Locker CLI. Type 'help' for commands, 'exit' to quit.");
        System.out.print("> ");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if ("exit".equalsIgnoreCase(line.trim())) {
                System.out.println("Bye.");
                break;
            }

            String output = app.run(line);
            if (output != null) {
                System.out.println(output);
            }
            System.out.print("> ");
        }
    }
}
