package com.carrental;

import com.carrental.dao.BranchDAO;
import com.carrental.dao.VehicleDAO;
import com.carrental.model.Branch;
import com.carrental.model.Vehicle;
import com.carrental.service.BookingService;
import com.carrental.strategy.CheapestFirstStrategy;
import com.carrental.strategy.HourlyPricing;
import com.carrental.payment.UPIPayment;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        BranchDAO branchDAO = new BranchDAO();
        VehicleDAO vehicleDAO = new VehicleDAO();
        BookingService bookingService = new BookingService();

        System.out.println("=== Car Rental System ===");

        while (true) {
            System.out.println("\n1. Add Branch\n2. Add Vehicle\n3. View Branch Vehicles\n4. View All Available Vehicles\n5. Book Vehicle\n6. Exit");
            System.out.print("Enter choice: ");
            int ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1 -> {
                    System.out.print("Branch name: "); String bname = sc.nextLine();
                    System.out.print("Location: "); String loc = sc.nextLine();
                    Branch b = new Branch(bname, loc);
                    branchDAO.insertBranch(b);
                    System.out.println("Branch added: " + b);
                }
                case 2 -> {
                    List<Branch> branches = branchDAO.getAllBranches();
                    if (branches.isEmpty()) { System.out.println("Add a branch first."); break; }
                    System.out.println("Choose branch id to add vehicle to:"); for (Branch br: branches) System.out.println(br.getId()+": "+br.getName());
                    int bid = Integer.parseInt(sc.nextLine());
                    System.out.print("Model: "); String model = sc.nextLine();
                    System.out.print("Type (Sedan/SUV/Hatchback): "); String type = sc.nextLine();
                    System.out.print("Price (base): "); double price = Double.parseDouble(sc.nextLine());
                    Vehicle v = new Vehicle(model, type, price, "Available", bid);
                    vehicleDAO.insertVehicle(v);
                    System.out.println("Vehicle added: " + v);
                }
                case 3 -> {
                    System.out.print("Enter branch id: "); int bid = Integer.parseInt(sc.nextLine());
                    List<Vehicle> vehicles = vehicleDAO.getVehiclesByBranch(bid);
                    vehicles.forEach(System.out::println);
                }
                case 4 -> {
                    List<Vehicle> available = vehicleDAO.getAllAvailableVehicles();
                    available.forEach(System.out::println);
                }
                case 5 -> {
                    List<Vehicle> avail = vehicleDAO.getAllAvailableVehicles();
                    if (avail.isEmpty()) { System.out.println("No vehicles available"); break; }
                    Vehicle chosen = bookingService.selectVehicle(avail, new CheapestFirstStrategy());
                    System.out.println("Chosen vehicle: " + chosen);
                    System.out.print("Enter customer name: "); String cname = sc.nextLine();
                    LocalDate start = LocalDate.now();
                    LocalDate end = start.plusDays(1);
                    double amount = bookingService.calculatePrice(chosen, new HourlyPricing(), 24); // 24 hours
                    boolean ok = bookingService.bookVehicle(chosen.getId(), cname, start, end, amount, new UPIPayment());
                    System.out.println(ok ? "Booking successful" : "Booking failed");
                }
                case 6 -> { System.out.println("Goodbye"); System.exit(0); }
                default -> System.out.println("Invalid choice"); 
            }
        }
    }
}
