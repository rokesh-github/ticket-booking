import java.util.Scanner;

class Movie {

    int movieId;
    String movieName;
    int availableSeats;
    double ticketPrice;

    // Constructor
    Movie(int movieId, String movieName, int availableSeats, double ticketPrice) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    // Display Movie Details
    void displayMovie() {

        System.out.println("-----------------------------------");
        System.out.println("Movie ID       : " + movieId);
        System.out.println("Movie Name     : " + movieName);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Ticket Price   : " + ticketPrice);
        System.out.println("-----------------------------------");
    }

    // Book Tickets
    void bookTickets(int seats) {

        if(seats <= availableSeats) {

            availableSeats = availableSeats - seats;

            double total = seats * ticketPrice;

            System.out.println("Tickets Booked Successfully");
            System.out.println("Total Amount : " + total);
        }
        else {

            System.out.println("Not Enough Seats Available");
        }
    }
}

public class TheaterBookingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Movie Array
        Movie movies[] = new Movie[3];

        movies[0] = new Movie(101, "Leo", 50, 150);
        movies[1] = new Movie(102, "GOAT", 40, 180);
        movies[2] = new Movie(103, "Vikram", 30, 200);

        int choice;

        do {

            System.out.println("\n====== THEATER TICKET BOOKING SYSTEM ======");

            System.out.println("1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. Check Available Seats");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                // View Movies
                case 1:

                    for(int i = 0; i < movies.length; i++) {

                        movies[i].displayMovie();
                    }

                    break;

                // Book Ticket
                case 2:

                    System.out.print("Enter Movie ID : ");

                    int movieId = sc.nextInt();

                    boolean found = false;

                    for(int i = 0; i < movies.length; i++) {

                        if(movies[i].movieId == movieId) {

                            System.out.print("Enter Number of Seats : ");

                            int seats = sc.nextInt();

                            movies[i].bookTickets(seats);

                            found = true;

                            break;
                        }
                    }

                    if(found == false) {

                        System.out.println("Movie Not Found");
                    }

                    break;

                // Check Seats
                case 3:

                    System.out.print("Enter Movie ID : ");

                    int checkId = sc.nextInt();

                    boolean seatFound = false;

                    for(int i = 0; i < movies.length; i++) {

                        if(movies[i].movieId == checkId) {

                            System.out.println("Available Seats : " + movies[i].availableSeats);

                            seatFound = true;

                            break;
                        }
                    }

                    if(seatFound == false) {

                        System.out.println("Movie Not Found");
                    }

                    break;

                // Exit
                case 4:

                    System.out.println("Thank You");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);

        sc.close();
    }
}