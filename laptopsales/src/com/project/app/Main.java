package com.project.app;

import com.project.dao.LaptopDAO;
import com.project.model.Laptop;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LaptopDAO dao = new LaptopDAO();
        int choice;

        do {
            System.out.println("\n--- Laptop Sales System ---");
            System.out.println("1. Add Laptop");
            System.out.println("2. View All");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Model: ");
                    String model = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    dao.addLaptop(new Laptop(brand, model, price, qty));
                    break;

                case 2:
                    List<Laptop> list = dao.getAllLaptops();
                    for (Laptop l : list) {
                        System.out.println(l.getLaptopId() + " | " + l.getBrand() +
                                " | " + l.getModel() + " | " +
                                l.getPrice() + " | " + l.getQuantity());
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("New Price: ");
                    double newPrice = sc.nextDouble();
                    System.out.print("New Quantity: ");
                    int newQty = sc.nextInt();

                    dao.updateLaptop(id, newPrice, newQty);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int delId = sc.nextInt();
                    dao.deleteLaptop(delId);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}