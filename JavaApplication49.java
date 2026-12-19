package javaapplication49;
 
import java.util.Scanner;
import java.util.InputMismatchException;
 
abstract class Vehicle {
 
    private String vehicleNumber;
    private int entryTime;
    private int exitTime;
 
    public Vehicle(String vehicleNumber, int entryTime) {
        this.vehicleNumber = vehicleNumber;
        this.entryTime = entryTime;
    }
 
    public String getVehicleNumber() {
        return vehicleNumber;
    }
 
    public void setExitTime(int exitTime) {
        this.exitTime = exitTime;
    }
 
    public int getParkingDuration() {
        int duration = exitTime - entryTime;
 
        if (duration <= 0) {
            return -1;   
        } else {
            return duration;
        }
    }
 
    public abstract double calculateCharges();
}
 
class Car extends Vehicle {
 
    private final double RATE_PER_HOUR = 50;
 
    public Car(String vehicleNumber, int entryTime) {
        super(vehicleNumber, entryTime);
    }
 
    @Override
    public double calculateCharges() {
        int hours = getParkingDuration();
 
        if (hours <= 0) {
            return -1;
        } else {
            return hours * RATE_PER_HOUR;
        }
    }
}
 
class Motorbike extends Vehicle {
 
    private final double RATE_PER_HOUR = 30;
 
    public Motorbike(String vehicleNumber, int entryTime) {
        super(vehicleNumber, entryTime);
    }
 
    @Override
    public double calculateCharges() {
        int hours = getParkingDuration();
 
        if (hours <= 0) {
            return -1;
        } else {
            return hours * RATE_PER_HOUR;
        }
    }
}
 
class Ticket {
 
    private int ticketId;
    private Vehicle vehicle;
    private double charges;
 
    public Ticket(int ticketId, Vehicle vehicle) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
    }
 
    public int getTicketId() {
        return ticketId;
    }
 
    public Vehicle getVehicle() {
        return vehicle;
    }
 
    public void generateBill() {
        charges = vehicle.calculateCharges();
    }
 
    public void displayTicket() {
        System.out.println("----- Parking Ticket -----");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Vehicle Number: " + vehicle.getVehicleNumber());
        System.out.println("Parking Charges: Rs. " + charges);
    }
}
 
class ParkingLot {
 
    private int totalSlots;
    private int availableSlots;
    private Ticket[] tickets;
    private int ticketCounter = 0;
 
    public ParkingLot(int totalSlots) {
        this.totalSlots = totalSlots;
        this.availableSlots = totalSlots;
        tickets = new Ticket[totalSlots];
    }
 
    public void parkVehicle(Vehicle vehicle) {
 
        if (availableSlots == 0) {
            System.out.println("Parking Full");
            return;
        }
 
        Ticket ticket = new Ticket(++ticketCounter, vehicle);
        tickets[ticketCounter - 1] = ticket;
        availableSlots--;
 
        System.out.println("Vehicle Parked Successfully");
        System.out.println("Ticket ID: " + ticketCounter);
    }
 
    public void exitVehicle(int ticketId, int exitTime) {
 
        for (int i = 0; i < ticketCounter; i++) {
 
            if (tickets[i] != null && tickets[i].getTicketId() == ticketId) {
 
                Vehicle v = tickets[i].getVehicle();
                v.setExitTime(exitTime);
 
                if (v.getParkingDuration() <= 0) {
                    System.out.println("Invalid Parking Duration");
                    return;
                }
 
                tickets[i].generateBill();
                tickets[i].displayTicket();
 
                tickets[i] = null;
                availableSlots++;
 
                System.out.println("Vehicle Exited Successfully");
                return;
            }
        }
        System.out.println("Invalid Ticket ID");
    }
 
    public void displayStatus() {
        System.out.println("Total Slots: " + totalSlots);
        System.out.println("Available Slots: " + availableSlots);
    }
}
 
public class JavaApplication49 {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
        ParkingLot parkingLot = new ParkingLot(3);
 
        while (true) {
            try {
                System.out.println("\n=== Smart Parking System ===");
                System.out.println("1. Park Car");
                System.out.println("2. Park Motorbike");
                System.out.println("3. Exit Vehicle");
                System.out.println("4. View Parking Status");
                System.out.println("5. Exit System");
                System.out.print("Enter choice: ");
 
                int choice = sc.nextInt();
                sc.nextLine();   
 
                switch (choice) {
 
                    case 1:
                        System.out.print("Enter Car Number: ");
                        String carNum = sc.nextLine();
                        System.out.print("Enter Entry Time (hours only): ");
                        int carTime = sc.nextInt();
                        sc.nextLine();
                        parkingLot.parkVehicle(new Car(carNum, carTime));
                        break;
 
                    case 2:
                        System.out.print("Enter Bike Number: ");
                        String bikeNum = sc.nextLine();
                        System.out.print("Enter Entry Time (hours only): ");
                        int bikeTime = sc.nextInt();
                        sc.nextLine();
                        parkingLot.parkVehicle(new Motorbike(bikeNum, bikeTime));
                        break;
 
                    case 3:
                        System.out.print("Enter Ticket ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Exit Time: ");
                        int exitTime = sc.nextInt();
                        sc.nextLine();
                        parkingLot.exitVehicle(id, exitTime);
                        break;
 
                    case 4:
                        parkingLot.displayStatus();
                        break;
 
                    case 5:
                        System.out.println("System Closed");
                        return;
 
                    default:
                        System.out.println("Invalid Choice");
                }
 
            } catch (InputMismatchException e) {
                System.out.println("Invalid input type. Please enter numbers only.");
                sc.nextLine(); 
            }
        }
    }
}

