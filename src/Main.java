import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String BUSINESS_NAME = "GreenLeaf Wellness & Spa";
    private static final String PACKAGE_FILE = "src/packages.txt";
    private static final String OUTPUT_FILE = "src/bookings.txt";

    static void main(String[] args) {
        System.out.println("Welcome to " + BUSINESS_NAME);
        System.out.println("Appointment Booking System");

        List<Package> packages;

        try{
            packages = loadPackages(PACKAGE_FILE);
        }
        catch (IOException e){
            System.err.println("Error loading packages from "+ PACKAGE_FILE + ": " + e.getMessage());
            return;
        }

        System.out.println("Packages available today:");
        for(Package p : packages){
            System.out.println(p.formatDisplayLine());
        }
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Client Name      : ");
            String name = sc.nextLine();

            System.out.print("Age             : ");
            int age = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Contact Number  : ");
            String contact = sc.nextLine();

            Client client = new Client(name, age, contact);

            System.out.print("Enter package Id: ");
            String inputId = sc.nextLine().trim().toUpperCase();
            Package selectedPackage = findById(packages, inputId);

            if (selectedPackage == null) {
                System.out.println("Booking cannot be completed: Table ID '" + inputId + "' not found.");
                return;
            }

            System.out.print("Number of People : ");
            int people = Integer.parseInt(sc.nextLine().trim());

            if (selectedPackage.hasEnoughSlots(people)) {
                System.out.println("Booking cannot be completed: Only " + selectedPackage.getAvailableSlots()
                        + " seat(s) available for " + selectedPackage.getPackageName() + ".");
                return;
            }
            System.out.print("Payment method (CASH/CARD): ");
            PaymentMethod payment = PaymentMethod.fromString(sc.nextLine());

            Booking booking = new Booking(client, selectedPackage, payment, people);
            saveBooking(booking);

            System.out.printf("Final amount to pay: Rs.%.2f\n", booking.getFinalAmount());
            System.out.println("Booking Confirmed! Reservation saved to " + Main.OUTPUT_FILE);

        }catch (IOException e) {
            System.err.println("Error saving file to "+ OUTPUT_FILE);;
        }catch (NumberFormatException e){
            System.err.println("Enter numbers only for age and guest");
        }catch (IllegalArgumentException e){
            System.err.println("Booking cannot complete: " + e.getMessage());
        }catch (Exception e){
            System.err.println("Something went wrong");
            e.printStackTrace();
        }



    }
    private static void saveBooking(Booking booking) throws IOException{
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(Main.OUTPUT_FILE, true))){
            writer.write(booking.toReceiptString());
            writer.newLine();
            writer.newLine();
        }
    }

    private static Package findById(List<Package> packages, String inputId){
        for (Package p : packages){
            if(p.getPackageId().equalsIgnoreCase(inputId)){
                return p;
            }
        }
        return null;
    }

    private static List<Package> loadPackages(String filename) throws IOException{
        List<Package> loadedPackage = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
            String line;
            while ((line = reader.readLine()) != null){
                if(line.isBlank()){
                    continue;
                }
                String[] parts = line.split(",");

                String id = parts[0].trim();
                String packageName = parts[1].trim();
                String therapyCategory = parts[2].trim();
                int capacity = Integer.parseInt(parts[3].trim());
                String timeSlot = parts[4].trim();
                int availableSlots = Integer.parseInt(parts[5].trim());
                double pricePerGuest = Double.parseDouble(parts[6].trim());

                loadedPackage.add(new Package(id, packageName, therapyCategory, capacity,
                        timeSlot, availableSlots, pricePerGuest));
            }
        }
        return loadedPackage;
    }
}
