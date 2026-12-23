
package org.example;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("================================");
        System.out.println("       CODEALPHA TASK MANAGER");
        System.out.println("================================");

        while (running) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter task name: ");
                    String task = scanner.nextLine();

                    try {
                        manager.addTask(task);
                        System.out.println("Task added successfully!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "2":
                    if (manager.getTaskCount() == 0) {
                        System.out.println("No tasks available.");
                    } else {
                        System.out.println("\nYour Tasks:");

                        for (int i = 0; i < manager.getTaskCount(); i++) {
                            String status = manager.isCompleted(i)
                                    ? "Completed" : "Pending";

                            System.out.println((i + 1) + ". "
                                    + manager.getTasks().get(i)
                                    + " [" + status + "]");
                        }
                    }
                    break;

                case "3":
                    System.out.print("Enter task number: ");

                    try {
                        int number = Integer.parseInt(scanner.nextLine());
                        manager.completeTask(number - 1);
                        System.out.println("Task completed successfully!");
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "4":
                    running = false;
                    System.out.println("Thank you for using Task Manager!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}
