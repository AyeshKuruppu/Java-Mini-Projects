//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try {
            Scanner Book_Store_Inventory_Scanner = new Scanner(System.in);

            ArrayList<String> BookTitle = new ArrayList<>(Arrays.asList(
                    "Java Programming Language", "Python Programming Language", "JavaScript Programming Language",
                    "PHP Programming Language", "C++ Programming Language", "React FrameWork", "Laravel FrameWork",
                    "HTML/CSS", "TypeScript Programming", "DJANGO FrameWork", "Operating System", "Software Engineering",
                    "Database Management System", "Data Structures and Algorithms", "Computer Architecture",
                    "Computer Networking", "Machine Learning", "Artificial Intelligent", "Calculus", "Probability and Statistics"
            ));

            ArrayList<String> Authors = new ArrayList<>(Arrays.asList(
                    "James Gosling", "Guido van Rossum", "Brendan Eich", "Rasmus Lerdorf", "Bjarne Stroustrup",
                    "Jorden Walke", "Taylor Otwel", "Tim Barnes Lee", "Anders Hejlsberg", "Adrian Holovaty",
                    "Abraham Silberchartz", "Ian Somerville", "Ramakrishna Rahu", "Narasimha Karumanchi", "David Patterson",
                    "Andrew S. Tanenbaum", "Andriy Burkov", "Patrick Winston", "Hk Das", "Hk Das"
            ));

            ArrayList<Integer> BookIDs = new ArrayList<>(Arrays.asList(
                    101, 102, 103, 104, 105, 106, 107, 108, 109, 110,
                    111, 112, 113, 114, 115, 116, 117, 118, 119, 120
            ));

            ArrayList<Double> Prices = new ArrayList<>(Arrays.asList(
                    350.0, 400.0, 500.0, 450.0, 650.0, 600.0, 550.0, 700.0, 600.0, 700.0,
                    750.0, 600.0, 500.0, 700.0, 400.0, 500.0, 750.0, 800.0, 900.0, 900.0
            ));

            ArrayList<Integer> BookQuantity = new ArrayList<>(Arrays.asList(
                    1000, 1500, 2000, 2500, 1500, 2000,
                    2500, 1500, 1000, 2000, 3000,
                    3500, 3500, 2000, 2500,
                    3000, 3500, 4000, 3000, 4000
            ));

            boolean exit = false;

            while (!exit) {
                System.out.println("<<<----------   Book Store Inventory Management System    ----------->>>");
                System.out.println("1 --> Search for a Book-ID");
                System.out.println("2 --> Check if a book is out of stock");
                System.out.println("3 --> Display all available books");
                System.out.println("4 --> Register new book");
                System.out.println("5 --> Buy books");
                System.out.println("6 --> Exit");
                System.out.println("---------- Choose an Option ----------");

                int choise = Book_Store_Inventory_Scanner.nextInt();

                switch (choise) {
                    case 1:
                        System.out.println("Enter the Book ID to search : ");
                        int searchID = Book_Store_Inventory_Scanner.nextInt();
                        boolean found = false;

                        for (int i = 0; i < BookIDs.size(); i++) {
                            if (BookIDs.get(i) == searchID) {
                                found = true;
                                System.out.println("Book ID       : " + BookIDs.get(i));
                                System.out.println("Book Title    : " + BookTitle.get(i));
                                System.out.println("Book Author   : " + Authors.get(i));
                                System.out.println("Book Price    : " + Prices.get(i));
                                System.out.println("Book Quantity : " + BookQuantity.get(i));
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Book ID " + searchID + " not found in the Stock");
                        }
                        break;

                    case 2:
                        System.out.println("Enter a Book ID to check stock : ");
                        int stockID = Book_Store_Inventory_Scanner.nextInt();
                        found = false;

                        for (int i = 0; i < BookIDs.size(); i++) {
                            if (BookIDs.get(i) == stockID) {
                                found = true;
                                if (BookQuantity.get(i) == 0) {
                                    System.out.println("Book : " + BookTitle.get(i) + " is out of stock.");
                                } else {
                                    System.out.println("Book : " + BookTitle.get(i) + " has with the quantity of : " + BookQuantity.get(i));
                                }
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Book ID not found.");
                        }
                        break;

                    case 3:
                        System.out.printf("%-10s %-35s %-30s %-10s %-10s\n", "ID", "Title", "Author", "Price", "Qty");
                        for (int i = 0; i < BookIDs.size(); i++) {
                            System.out.printf("%-10d %-35s %-30s %-10.2f %-10d\n",
                                    BookIDs.get(i), BookTitle.get(i), Authors.get(i), Prices.get(i), BookQuantity.get(i));
                        }
                        break;

                    case 4:
                        System.out.println("---------- New Book Registration ----------");
                        System.out.print("Enter Book Title   : ");
                        Book_Store_Inventory_Scanner.nextLine();
                        String title = Book_Store_Inventory_Scanner.nextLine();

                        System.out.print("Enter Author       : ");
                        String author = Book_Store_Inventory_Scanner.nextLine();

                        System.out.print("Enter Book ID      : ");
                        int newBookID = Book_Store_Inventory_Scanner.nextInt();

                        System.out.print("Enter Price        : ");
                        double price = Book_Store_Inventory_Scanner.nextDouble();

                        System.out.print("Enter Quantity     : ");
                        int quantity = Book_Store_Inventory_Scanner.nextInt();

                        BookTitle.add(title);
                        Authors.add(author);
                        BookIDs.add(newBookID);
                        Prices.add(price);
                        BookQuantity.add(quantity);

                        System.out.println("------------------------------------------------------------------------------------");
                        System.out.println("Book : " + title + " registered successfully with the quantity of : " + quantity);
                        System.out.println("------------------------------------------------------------------------------------");
                        break;

                    case 5:
                        System.out.println("Enter how many books you want to buy:");
                        int noOfBooks = Book_Store_Inventory_Scanner.nextInt();
                        double TotalCost = 0;

                        for (int i = 0; i < noOfBooks; i++) {

                            System.out.println("Enter Book ID :");
                            int BookID = Book_Store_Inventory_Scanner.nextInt();
                            boolean isAvailable = false;

                            for (int j = 0; j < BookIDs.size(); j++) {
                                if (BookIDs.get(j) == BookID) {
                                    System.out.println("Book : " + BookTitle.get(j));
                                    System.out.println("Enter quantity to buy :");
                                    int quantityOfBook = Book_Store_Inventory_Scanner.nextInt();

                                    if (quantityOfBook <= BookQuantity.get(j)) {
                                        double cost = Prices.get(j) * quantityOfBook;
                                        TotalCost += cost;
                                        BookQuantity.set(j, BookQuantity.get(j) - quantityOfBook);
                                        System.out.println("Added to bill : " + BookTitle.get(j) + " | Qty: " + quantityOfBook + " | Cost: Rs " + cost);
                                    } else {
                                        System.out.println("Only " + BookQuantity.get(j) + " in stock.");
                                    }
                                    isAvailable = true;
                                    break;
                                }
                            }

                            if (!isAvailable) {
                                System.out.println("Book ID not found.");
                            }
                        }

                        System.out.println("Total Bill: Rs " + TotalCost);
                        break;

                    case 6:
                        exit = true;
                        System.out.println("Thanks for using the Book Store Inventory System!");
                        break;

                    default:
                        System.err.println("Invalid option : Please Enter Valid Option.");
                        break;
                }

                System.out.println();
            }

            Book_Store_Inventory_Scanner.close();

        } catch (Exception e) {
            System.err.println("Error : Please Enter Valid Input");
        }
    }
}