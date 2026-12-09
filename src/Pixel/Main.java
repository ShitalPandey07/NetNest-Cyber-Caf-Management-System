package Pixel;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CafeManager cafe = new CafeManager();

        // Cafe ke PC
        cafe.addComputer("PC1", "Standard");
        cafe.addComputer("PC2", "Standard");
        cafe.addComputer("PC3", "Gaming");
        cafe.addComputer("PC4", "Gaming");
        cafe.addComputer("PC5", "VIP");

        System.out.println("----Welcome to PixelZone Gaming Cafe----");

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("1. Show Computers");
            System.out.println("2. Start Session & Generate Bill");
            System.out.println("3. Billing History");
            System.out.println("4. View Feedback");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
            	int ch = Integer.parseInt(sc.nextLine());

                switch (ch) {
                    case 1:
                        cafe.showComputers();
                        break;

                    case 2:
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();

                        System.out.println("Available computers:");
                        cafe.showComputers();
                        System.out.print("Select computer (e.g. PC1): ");
                        String pcId = sc.nextLine().trim().toUpperCase();

                        System.out.print("Hours played: ");
                        double hours = Double.parseDouble(sc.nextLine());
                        Bill bill = cafe.generateBill(name, pcId, hours);

                        System.out.println();
                        System.out.println("======== BILL ========");
                        System.out.println("Bill No  : " + bill.getBillNo());
                        System.out.println("Customer : " + bill.getCustomerName());
                        System.out.println("Computer : " + bill.getComputerId());
                        System.out.println("Hours    : " + bill.getHours());
                        System.out.println("Total    : Rs." + bill.getTotal());
                        System.out.println("======================");
                        System.out.print("Give rating (1 to 5): ");
                        int rating = Integer.parseInt(sc.nextLine());
                        System.out.print("Write your feedback: ");
                        String comment = sc.nextLine();

                        cafe.addFeedback(bill, rating, comment);
                        System.out.println("Thank you for your feedback!");
                        break;

                    case 3:
                        cafe.showBills();
                        break;

                    case 4:
                        cafe.showFeedback();
                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println("Enter valid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number only.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
        System.out.println("Thank you! Visit again.");
    }
}