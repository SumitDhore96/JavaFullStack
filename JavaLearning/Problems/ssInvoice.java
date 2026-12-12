import java.util.Scanner;

public class ssInvoice {

    // Method to read a valid integer
    static int readInteger(Scanner sc, String message) {
        int value;

        while (true) {
            System.out.print(message);

            try {
                value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== WORKSHOP REGISTRATION =====");

            // Participant name
            System.out.print("Enter participant name (or EXIT to stop): ");
            String name = sc.nextLine().trim();

            if (name.equalsIgnoreCase("EXIT")) {
                System.out.println("Registration process ended.");
                break;
            }

            // Validate name
            if (name.isEmpty()) {
                System.out.println("Name cannot be blank!");
                continue;
            }

            // Number of seats
            int seats;

            while (true) {
                seats = readInteger(sc, "Enter number of seats: ");

                if (seats >= 1 && seats <= 20) {
                    break;
                } else {
                    System.out.println("Seats must be between 1 and 20!");
                }
            }

            // Ticket category
            int category;

            while (true) {
                System.out.println("\nSelect Ticket Category:");
                System.out.println("1. Student");
                System.out.println("2. Professional");

                category = readInteger(sc, "Enter category: ");

                if (category == 1 || category == 2) {
                    break;
                } else {
                    System.out.println("Invalid category! Choose 1 or 2.");
                }
            }

            // Early bird status
            String earlyBird;

            while (true) {
                System.out.print("Early bird registration? (Y/N): ");
                earlyBird = sc.nextLine().trim();

                if (earlyBird.equalsIgnoreCase("Y") ||
                    earlyBird.equalsIgnoreCase("N")) {
                    break;
                } else {
                    System.out.println("Enter only Y or N!");
                }
            }

            // Ticket price
            double ticketPrice;
            String categoryName;

            if (category == 1) {
                ticketPrice = 1200;
                categoryName = "Student";
            } else {
                ticketPrice = 2000;
                categoryName = "Professional";
            }

            // Calculate subtotal
            double subtotal = ticketPrice * seats;

            // Early bird discount
            double earlyDiscount = 0;

            if (earlyBird.equalsIgnoreCase("Y")) {
                earlyDiscount = subtotal * 0.10;
            }

            double amountAfterEarlyDiscount =
                    subtotal - earlyDiscount;

            // Group discount
            double groupDiscount = 0;

            if (seats >= 5) {
                groupDiscount = amountAfterEarlyDiscount * 0.05;
            }

            // Taxable amount
            double taxableAmount =
                    amountAfterEarlyDiscount - groupDiscount;

            // GST calculation
            double gst = taxableAmount * 0.18;

            // Final payable amount
            double finalAmount = taxableAmount + gst;

            // Print invoice
            System.out.println("\n========== WORKSHOP INVOICE ==========");

            System.out.println("Participant Name : " + name);
            System.out.println("Ticket Category  : " + categoryName);
            System.out.println("Number of Seats  : " + seats);
            System.out.printf("Ticket Price     : Rs. %.2f%n", ticketPrice);

            System.out.println("--------------------------------------");

            System.out.printf("Subtotal         : Rs. %.2f%n", subtotal);
            System.out.printf("Early Discount   : Rs. %.2f%n", earlyDiscount);
            System.out.printf("Group Discount   : Rs. %.2f%n", groupDiscount);
            System.out.printf("Taxable Amount   : Rs. %.2f%n", taxableAmount);
            System.out.printf("GST (18%%)        : Rs. %.2f%n", gst);

            System.out.println("--------------------------------------");

            System.out.printf("FINAL PAYABLE    : Rs. %.2f%n", finalAmount);

            System.out.println("======================================");
        }

        sc.close();
    }
}