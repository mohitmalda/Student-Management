package StudentManagement;
public class CinemaApp {
    public static void main(String[] args) throws InterruptedException{
        TicketCounter Tc=new TicketCounter();
        Thread t1=new Thread(new BookingTask(Tc, "Ailce",3 ));
        Thread t2=new Thread(new BookingTask(Tc, "Bob",2 ));
        Thread t3=new Thread(new BookingTask(Tc, "Charlie",2 ));
          t1.start();
          t2.start();
          t3.start();
          t1.join();
          t2.join();
          t3.join();
          System.out.println("Booking window closed");
          System.out.println("HI");
          System.out.println("NO");
          String name="Khusal";
    }
}
class TicketCounter{
    private int availableSeats=5;
    synchronized void bookTicket(String custName,int requestedSeats){
        if(requestedSeats<=availableSeats){
            System.out.println(custName+" booked "+requestedSeats+" seats(s)");
            availableSeats-=requestedSeats;
            System.out.println("Remaining seats "+availableSeats);
        }
        else{
            System.out.println("Sorry "+custName+" not Enough seats(s)");
        }
    }
}
class BookingTask implements  Runnable{
      private TicketCounter Counter;
      private String CustomerName;
      private int seatToBooks;
      BookingTask(TicketCounter Counter,String CustomerName,int seatToBooks){
        this.Counter=Counter;
        this.CustomerName=CustomerName;
        this.seatToBooks=seatToBooks;
      }
      public void run(){
        Counter.bookTicket(CustomerName, seatToBooks);
      }
}
