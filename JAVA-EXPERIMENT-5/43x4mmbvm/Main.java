import java.util.*;
class TicketBookingSystem {
    private int totalSeats;
    private int nextSeat = 1;
    public TicketBookingSystem(int totalSeats) {
        this.totalSeats = totalSeats;
    }
    public synchronized void bookSeats(String userName, int seatCount) {
        for (int i = 0; i < seatCount; i++) {
            if (nextSeat <= totalSeats) {
                System.out.println(userName + " booked seat " + nextSeat);
                nextSeat++;
            } else {
                System.out.println(userName + " booking failed: No seats available");
                break;
            }
        }
    }
}
class BookingThread extends Thread {
    private TicketBookingSystem system;
    private String userName;
    private int seatCount;
    public BookingThread(TicketBookingSystem system, String userName, int seatCount) {
        this.system = system;
        this.userName = userName;
        this.seatCount = seatCount;
    }
    @Override
    public void run() {
        system.bookSeats(userName, seatCount);
    }
}
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int totalSeats = Integer.parseInt(sc.nextLine().trim());
        TicketBookingSystem system = new TicketBookingSystem(totalSeats);
        List<BookingThread> vipThreads = new ArrayList<>();
        List<BookingThread> regularThreads = new ArrayList<>();
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) break;
            String[] parts = line.split("\\s+");
            if (parts.length < 2) continue;
            String userType = parts[0];
            String userName = parts[1];
            int seatCount = 1;
            if (parts.length >= 3) {
                try {
                    seatCount = Integer.parseInt(parts[2]);
                } catch (NumberFormatException e) {
                    seatCount = 1;
                }
            }
            BookingThread thread = new BookingThread(system, userName, seatCount);
            if (userType.equalsIgnoreCase("VIP")) {
                vipThreads.add(thread);
            } else {
                regularThreads.add(thread);
            }
        }
        sc.close();
        // Process VIP first
        for (Thread t : vipThreads) {
            t.start();
            t.join();
        }
        // Then Regular
        for (Thread t : regularThreads) {
            t.start();
            t.join();
        }
    }
}
