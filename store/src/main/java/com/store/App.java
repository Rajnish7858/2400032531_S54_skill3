package com.store;

import com.klu.store.dao.ProductDAO;
import com.klu.store.entity.Product;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        int choice;

        do {
            System.out.println("\n=== PRODUCT MENU ===");
            System.out.println("1. Insert Product");
            System.out.println("2. View Product by ID");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. List All Products");

            // Skill-3 options
            System.out.println("6. Sort by Price (ASC)");
            System.out.println("7. Sort by Price (DESC)");
            System.out.println("8. Sort by Quantity (High → Low)");
            System.out.println("9. Pagination (First 3 Products)");
            System.out.println("10. Pagination (Next 3 Products)");
            System.out.println("11. Aggregate Operations");
            System.out.println("12. Price Range Filter");
            System.out.println("13. LIKE Queries");

            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    dao.save(new Product(name, desc, price, qty));
                    System.out.println("Product inserted.");
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    Product p = dao.getById(sc.nextInt());
                    System.out.println(p != null ? p : "Product not found");
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    Product up = dao.getById(sc.nextInt());
                    if (up == null) {
                        System.out.println("Product not found");
                        break;
                    }
                    System.out.print("New price: ");
                    up.setPrice(sc.nextDouble());
                    System.out.print("New qty: ");
                    up.setQty(sc.nextInt());
                    dao.update(up);
                    System.out.println("Updated.");
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    Product del = dao.getById(sc.nextInt());
                    if (del != null) {
                        dao.delete(del);
                        System.out.println("Deleted.");
                    } else {
                        System.out.println("Not found.");
                    }
                    break;

                case 5:
                    dao.getAll().forEach(System.out::println);
                    break;

                case 6:
                    dao.sortByPriceAsc().forEach(System.out::println);
                    break;

                case 7:
                    dao.sortByPriceDesc().forEach(System.out::println);
                    break;

                case 8:
                    dao.sortByQtyDesc().forEach(System.out::println);
                    break;

                case 9:
                    dao.getProductsWithPagination(0, 3).forEach(System.out::println);
                    break;

                case 10:
                    dao.getProductsWithPagination(3, 3).forEach(System.out::println);
                    break;

                case 11:
                    System.out.println("Total Products: " + dao.countAllProducts());
                    System.out.println("Available Products: " + dao.countAvailableProducts());

                    System.out.println("Count by Description:");
                    for (Object[] row : dao.countByDescription()) {
                        System.out.println(row[0] + " → " + row[1]);
                    }

                    Object[] mm = dao.getMinMaxPrice();
                    System.out.println("Min Price: " + mm[0]);
                    System.out.println("Max Price: " + mm[1]);
                    break;

                case 12:
                    System.out.print("Min price: ");
                    double min = sc.nextDouble();
                    System.out.print("Max price: ");
                    double max = sc.nextDouble();
                    dao.getProductsByPriceRange(min, max)
                       .forEach(System.out::println);
                    break;

                case 13:
                    System.out.println("a. Starts with");
                    System.out.println("b. Ends with");
                    System.out.println("c. Contains");
                    System.out.println("d. Exact length");
                    char ch = sc.next().charAt(0);
                    sc.nextLine();

                    switch (ch) {
                        case 'a':
                            System.out.print("Enter letters: ");
                            dao.nameStartsWith(sc.nextLine()).forEach(System.out::println);
                            break;
                        case 'b':
                            System.out.print("Enter letters: ");
                            dao.nameEndsWith(sc.nextLine()).forEach(System.out::println);
                            break;
                        case 'c':
                            System.out.print("Enter pattern: ");
                            dao.nameContains(sc.nextLine()).forEach(System.out::println);
                            break;
                        case 'd':
                            System.out.print("Enter length: ");
                            dao.nameWithExactLength(sc.nextInt()).forEach(System.out::println);
                            break;
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}
