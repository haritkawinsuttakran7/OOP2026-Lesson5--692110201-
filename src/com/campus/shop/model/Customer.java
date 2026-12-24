package com.campus.shop.model;

public class Customer {
    private final int id;
    private final String name;
    private int points;
    private static int totalCustomers;
    public static final int MAX_POINTS = 1000;
    public String toString () {
        return "C" + id + " " + name + " (" + points + " pts)";
    }

    public static int getTotalCustomers () {
        return totalCustomers;
    }

    public Customer(String name, int points) {
        this.name = name;
        totalCustomers++;
        this.id = totalCustomers;
        addPoints(points);
    }

    public Customer(String name) {
        this(name, 0);
    }

    public int getId () {
        return id;
    }

    public String getName () {
        return name;
    }

    public int getPoints () {
        return points;
    }

    public void addPoints (int p) {
        if (p <= 0) {
            return;
        }
        points += p;
        if (points > MAX_POINTS) {
            points = MAX_POINTS;
        }
    }

    public boolean usePoints (int p) {
        if (p > 0 && p <= points) {
            points -= p;
            return true;
        }
        return false;
    }
}
