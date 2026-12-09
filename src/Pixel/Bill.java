package Pixel;

public class Bill {

    private int billNo;
    private String customerName;
    private String computerId;
    private double hours;
    private double total;
    private int rating;       
    private String comment;

    public Bill(int billNo, String customerName, String computerId, double hours, double total) {
        this.billNo = billNo;
        this.customerName = customerName;
        this.computerId = computerId;
        this.hours = hours;
        this.total = total;
        this.rating = 0;
        this.comment = "No comment";
    }

    public int getBillNo() {
        return billNo;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getComputerId() {
        return computerId;
    }

    public double getHours() {
        return hours;
    }

    public double getTotal() {
        return total;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "Bill No: " + billNo + " | " + customerName + " | " + computerId
                + " | " + hours + " hr | Rs." + total;
    }
}