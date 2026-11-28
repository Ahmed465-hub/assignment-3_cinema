import java.util.Scanner;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static void displayMenu() {
        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Seat");
        System.out.println("4. Display Movies");
        System.out.println("5. Statistics");
        System.out.println("6. Exit");
    }
    public static void main(String[] args) {
        Cinema cinema = new Cinema(5,6);
        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    cinema.displaySeats();
                    break;
                case 2:
                    System.out.print("Enter row and column to book seat: ");
                    int row,col;
                    row = scanner.nextInt();
                    col = scanner.nextInt();
                    cinema.bookSeat(row, col);
                    break;
                case 3:
                    System.out.print("Enter row and column to cancel seat: ");
                    row = scanner.nextInt();
                    col = scanner.nextInt();
                    cinema.cancelSeat(row-1, col-1);
                    break;
                case 4:
                    cinema.displayMovies();
                    break;
                case 5:
                    cinema.statistcs();
                    break;
                case 6:
                    System.out.println("goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }
}