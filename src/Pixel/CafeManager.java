package Pixel;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CafeManager {

    Map<String, String> computers = new LinkedHashMap<>();   
    List<Bill> billHistory = new ArrayList<>();               

    
    public void addComputer(String id, String type) {
        if (computers.containsKey(id)) {
            throw new IllegalArgumentException("Computer ID already exists.");
        }
        computers.put(id, type);
    }

    public double getRate(String type) {
        if (type.equals("Gaming")) {
            return 60;
        } else if (type.equals("VIP")) {
            return 100;
        } else {
            return 30;   
        }
    }

    public void showComputers() {
        for (String id : computers.keySet()) {
            String type = computers.get(id);
            System.out.println(id + " - " + type + " - Rs." + getRate(type) + "/hr");
        }
    }

    public Bill generateBill(String customerName, String computerId, double hours) {
        if (!computers.containsKey(computerId)) {
            throw new IllegalArgumentException("Computer not found.");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be greater than 0.");
        }

        double rate = getRate(computers.get(computerId));
        double total = rate * hours;

        Bill bill = new Bill(billHistory.size() + 1, customerName, computerId, hours, total);
        billHistory.add(bill);
        return bill;
    }

    public void addFeedback(Bill bill, int rating, String comment) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }
        bill.setRating(rating);
        bill.setComment(comment);
    }

    public void showBills() {
        if (billHistory.isEmpty()) {
            System.out.println("No bills yet.");
        } else {
            for (Bill b : billHistory) {
                System.out.println(b);
            }
        }
    }

    public void showFeedback() {
        int count = 0;
        int sum = 0;

        for (Bill b : billHistory) {
            if (b.getRating() > 0) {
                System.out.println(b.getCustomerName() + " - " + b.getRating() + "/5 - " + b.getComment());
                sum = sum + b.getRating();
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No feedback yet.");
        } else {
            System.out.println("Average rating: " + (double) sum / count + "/5");
        }
    }
}