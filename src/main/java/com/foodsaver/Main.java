package com.foodsaver;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final FoodRepository repository = new FoodRepository();
    private static final CustomerAuth auth = new CustomerAuth();
    private static final Scanner input = new Scanner(System.in);
    private static final List<BasketItem> basket = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("\n=== FOODSAVER: Smart Food Price Comparison ===");
        if (loginCustomer() == null) {
            return;
        }
        while (true) {
            System.out.println("\n1. View restaurants\n2. Search food / compare prices\n3. Add item to meal basket\n4. Compare meal basket\n5. Best value for money\n6. View basket\n0. Exit");
            System.out.print("Choose: ");
            switch (input.nextLine().trim()) {
                case "1" -> showRestaurants(); case "2" -> search(); case "3" -> addBasket(); case "4" -> compareBasket();
                case "5" -> bestValue(); case "6" -> showBasket(); case "0" -> { System.out.println("Thank you for using FoodSaver."); return; }
                default -> System.out.println("Please enter a number from 0 to 6.");
            }
        }
    }
    private static String loginCustomer() {
        while (true) {
            System.out.println("\n=== Customer Login ===");
            System.out.println("1. Login\n2. Register new customer\n0. Exit");
            System.out.print("Choose: ");
            switch (input.nextLine().trim()) {
                case "1" -> {
                    System.out.print("Email ID: ");
                    String email = input.nextLine().trim();
                    System.out.print("Password: ");
                    String password = input.nextLine();
                    try {
                        if (auth.login(email, password)) {
                            System.out.println("Login successful! Welcome, " + email + ".");
                            return email;
                        }
                        System.out.println("Invalid email ID or password. Please try again.");
                    } catch (Exception e) {
                        System.out.println("Unable to verify login: " + e.getMessage());
                    }
                }
                case "2" -> {
                    System.out.print("Email ID: ");
                    String email = input.nextLine().trim();
                    System.out.print("Password (min 4 chars): ");
                    String password = input.nextLine();
                    try {
                        if (auth.register(email, password)) {
                            System.out.println("Registration successful! Welcome, " + email + ".");
                            return email;
                        }
                        System.out.println("Email ID already registered. Please login.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Unable to register customer: " + e.getMessage());
                    }
                }
                case "0" -> {
                    System.out.println("Thank you for using FoodSaver.");
                    return null;
                }
                default -> System.out.println("Please enter 0, 1, or 2.");
            }
        }
    }

    private static void showRestaurants() { run(() -> repository.restaurants().forEach(System.out::println)); }
    private static void search() { System.out.print("Food name: "); run(() -> showItems(repository.search(input.nextLine()))); }
    private static void addBasket() {
        run(() -> { List<String> names=repository.foodNames(); System.out.println("Available: " + String.join(", ", names)); System.out.print("Food name: "); String name=input.nextLine().trim(); if (!names.stream().anyMatch(n->n.equalsIgnoreCase(name))) { System.out.println("Food not found."); return; } System.out.print("Quantity: "); int quantity=Integer.parseInt(input.nextLine()); if(quantity<1) throw new IllegalArgumentException("Quantity must be at least 1."); basket.add(new BasketItem(name,quantity)); System.out.println(name + " added to basket."); });
    }
    private static void compareBasket() {
        if (basket.isEmpty()) { System.out.println("Your basket is empty."); return; } run(() -> { Map<String,Double> totals=repository.compareBasket(basket); if(totals.isEmpty()) {System.out.println("No one restaurant has every selected item."); return;} totals.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(e->System.out.printf("%-20s Rs. %.2f%n",e.getKey(),e.getValue())); var best=totals.entrySet().stream().min(Map.Entry.comparingByValue()).orElseThrow(); System.out.printf("Best basket: %s (Rs. %.2f, including delivery)%n",best.getKey(),best.getValue()); });
    }
    private static void bestValue() { System.out.print("Food name: "); run(() -> { List<MenuItem> items=fetch(input.nextLine()); if(items.isEmpty()) return; items.stream().sorted(Comparator.comparingDouble(MenuItem::unitPrice)).forEach(i->System.out.printf("%-15s Rs. %.2f for %d serving(s) | Rs. %.2f per serving%n",i.restaurant(),i.price(),i.servingSize(),i.unitPrice())); MenuItem best=items.stream().min(Comparator.comparingDouble(MenuItem::unitPrice)).orElseThrow(); System.out.printf("Best value: %s — Rs. %.2f per serving.%n",best.restaurant(),best.unitPrice()); }); }
    private static void showBasket() { if(basket.isEmpty()) System.out.println("Your basket is empty."); else basket.forEach(i->System.out.printf("%s x%d%n",i.name(),i.quantity())); }
    private static List<MenuItem> fetch(String term) throws java.sql.SQLException, java.io.IOException { return repository.search(term); }
    private static void showItems(List<MenuItem> items) { if(items.isEmpty()) System.out.println("No matching food items found."); else items.forEach(i->System.out.printf("%-15s %-15s Rs. %.2f (%d serving)%n",i.restaurant(),i.name(),i.price(),i.servingSize())); }
    @FunctionalInterface private interface Action { void run() throws Exception; }
    private static void run(Action action) { try { action.run(); } catch (Exception e) { System.out.println("Unable to read the database: " + e.getMessage()); } }
}
