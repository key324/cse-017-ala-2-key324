/**
 * SeatReservation main class
 * @author: Keller Yan
 * @version: Java 11
 */
import java.util.Scanner;

public class SeatReservation {
    /**
     * Main method
     */
    public static void main(String[] args) {
        Airplane airplane = new Airplane("seatmap.txt");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print(airplane);
            if(handleOperationMenu(airplane, scanner)) break;
        }

        airplane.saveMap();
        System.out.println("Thank you for using my airplane seat reservation program");
        scanner.close();
    }

    /**
     * Handle the operation menu
     * @return whether or not the user has quit the program
     */
    private static boolean handleOperationMenu(Airplane airplane, Scanner scanner) {
        while (true) {
            System.out.println("Please select an operation:\n1: Reserve Seat\n2: Free a seat\n3: Quit");
            int input = scanner.nextInt();
            scanner.nextLine();

            if(input == 3) return true;

            try {
                if (input == 1) {
                    System.out.println("Enter a seat number:");
                    String seatNumber = scanner.nextLine();
                    if (airplane.reserveSeat(seatNumber)) {
                        System.out.println("\nSeat " + seatNumber + " successfully reserved.");
                    } else {
                        System.out.println("\nSeat " + seatNumber + " already reserved.");
                    }
                    return false;
                } else if (input == 2) {
                    System.out.println("Enter a seat number:");
                    String seatNumber = scanner.nextLine();
                    if (airplane.freeSeat(seatNumber)) {
                        System.out.println("\nSeat " + seatNumber + " successfully freed.");
                    } else {
                        System.out.println("\nSeat " + seatNumber + " already freed.");
                    }
                    return false;
                } else {
                    System.out.println("Invalid option. Please try again.\n");
                    continue;
                }
            } catch (InvalidSeatException e) {
                System.out.println(e.getMessage() + "\n");
            }
        }
    }
}