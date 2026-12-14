
import java.util.Scanner;

class TrainerSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double totalPayout = 0;

        System.out.println("Enter the number of trainers you want to calculate there salary : ");
        int num = Integer.parseInt(sc.nextLine());
        // Process three trainers
        for (int i = 1; i <= num; i++) {

            System.out.println("\n===== TRAINER " + i + " DETAILS =====");

            // Trainer name
            System.out.print("Enter trainer name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be blank.");
                i--;
                continue;
            }

            // Basic salary
            System.out.print("Enter basic salary: ");
            double salary;

            try {
                salary = Double.parseDouble(sc.nextLine());

                if (salary <= 0) {
                    System.out.println("Error: Salary must be greater than zero.");
                    i--;
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid salary!");
                i--;
                continue;
            }

            // Working days
            System.out.print("Enter working days (1-31): ");
            int workingDays;

            try {
                workingDays = Integer.parseInt(sc.nextLine());

                if (workingDays < 1 || workingDays > 31) {
                    System.out.println("Error: Working days must be between 1 and 31.");
                    i--;
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid working days!");
                i--;
                continue;
            }

            // Present days
            System.out.print("Enter present days: ");
            int presentDays;

            try {
                presentDays = Integer.parseInt(sc.nextLine());

                if (presentDays < 0) {
                    System.out.println("Error: Present days cannot be negative.");
                    i--;
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid present days!");
                i--;
                continue;
            }

            // Approved paid leave
            System.out.print("Enter approved paid leave days: ");
            int leaveDays;

            try {
                leaveDays = Integer.parseInt(sc.nextLine());

                if (leaveDays < 0 ||
                    presentDays + leaveDays > workingDays) {

                    System.out.println("Error: Invalid leave days.");
                    i--;
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid leave days!");
                i--;
                continue;
            }

            // Calculate payable days
            int payableDays = presentDays + leaveDays;

            // Calculate daily rate
            double dailyRate = salary / workingDays;

            // Calculate attendance percentage
            double attendance = (payableDays * 100.0) / workingDays;

            // Calculate gross payable
            double grossPayable = dailyRate * payableDays;

            // Attendance penalty
            double penalty = 0;

            if (payableDays < workingDays * 0.75) {
                penalty = salary * 0.02;
            }

            // Calculate final payable
            double finalPayable = grossPayable - penalty;

            if (finalPayable < 0) {
                finalPayable = 0;
            }

            // Add to total payout
            totalPayout += finalPayable;

            // Display salary details
            System.out.println("\n========== SALARY SLIP ==========");

            System.out.println("Trainer Name       : " + name);
            System.out.printf("Basic Salary       : Rs. %.2f%n", salary);
            System.out.println("Working Days       : " + workingDays);
            System.out.println("Present Days       : " + presentDays);
            System.out.println("Paid Leave Days    : " + leaveDays);
            System.out.println("Payable Days       : " + payableDays);

            System.out.printf("Daily Rate         : Rs. %.2f%n", dailyRate);
            System.out.printf("Attendance         : %.2f%%%n", attendance);
            System.out.printf("Gross Payable      : Rs. %.2f%n", grossPayable);
            System.out.printf("Attendance Penalty : Rs. %.2f%n", penalty);
            System.out.printf("Final Payable      : Rs. %.2f%n", finalPayable);

            System.out.println("=================================");
        }

        // Display total payout
        System.out.println("\n===== MONTHLY PAYOUT SUMMARY =====");
        System.out.printf("Total Payout for 3 Trainers: Rs. %.2f%n",
                          totalPayout);

        sc.close();
    }
}

