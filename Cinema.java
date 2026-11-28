public class Cinema{
    private char[][] seats;
    private String[] movieName={"superman","Avatar","minecraft","inside out","F1"};

    public Cinema(int rows, int cols){
        seats = new char[rows][cols];
        

    
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'o';
    }}}

    public char[][] getSeats(){
        return seats;
    }
    public void setSeats(char[][] seats){
        this.seats = seats;
    }
    public String[] getMovieName(){
        return movieName;
    }
    public void setMovieName(String[] movieName){
        this.movieName = movieName;
    }
    public void displaySeats(){
        System.out.println("Seats:");
        for(int i=0;i<5;i++){
            for(int j=0;j<6;j++){
                System.out.print(getSeats()[i][j]+" ");
            }
            System.out.println();
        }
    }

    public void bookSeat(int row, int col) {

    if (row < 1 || row > seats.length ||
        col < 1 || col > seats[0].length) {
        System.out.println("Invalid Seat.");
        return;
    }

    if (seats[row-1 ][col-1 ] == 'o') {
        seats[row-1 ][col-1 ] = 'x';
        System.out.println("Seat booked successfully");
    } else {
        System.out.println("Seat already booked");
    }
}
    public void cancelSeat(int row, int col){
        if (row < 1 || row > seats.length ||
        col < 1 || col > seats[0].length) {
        System.out.println("Invalid Seat.");
        return;
    }
        if(seats[row-1][col-1]=='x'){
            seats[row-1][col-1]='o';
            System.out.println("Seat cancelled successfully");
        }else{
            System.out.println("Seat is not booked");
        }
    }
    
    public void displayMovies(){
        System.out.println("Movies:");
        for(int i=0;i<5;i++){
            System.out.println((i+1)+". "+movieName[i]);
        }
        System.out.println("=============================");
    }
    public void statistcs(){
        int bookedSeats=0;
        int availableSeats=0;
         for(int i=0;i<seats.length;i++){
            for(int j=0;j<seats[i].length;j++){
                if(seats[i][j]=='x'){
                    bookedSeats++;
                }else{
                    availableSeats++;
                }
            }
        }
        System.out.println(" Booked Seats: "+bookedSeats+" Available Seats: "+availableSeats);
        
          double percentage = (bookedSeats * 100.0) /
            (seats.length * seats[0].length);

    System.out.println("Occupancy: " + percentage + "%");

    if (percentage > 80) {
        System.out.println("Almost Full!");
        }
    }
    
}
