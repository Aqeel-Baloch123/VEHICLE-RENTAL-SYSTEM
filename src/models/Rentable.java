package models;

public interface Rentable {
    double calculateRent(int days);
    double calculateFine(int extraDays);
}
