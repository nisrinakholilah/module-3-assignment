import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("Welcome to Smart City Management System");
            System.out.println("1. Add New Building");
            System.out.println("2. Add New Hospital");
            System.out.println("3. Add New Cinema");
            System.out.println("4. Add New Apartment");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter Building Name: ");
                    String bName = scanner.nextLine();

                    System.out.print("Enter Building Address: ");
                    String bAddress = scanner.nextLine();

                    System.out.print("Enter Number of Floors: ");
                    int bFloors = scanner.nextInt();
                    scanner.nextLine();

                    Building building = new Building(bName, bAddress, bFloors);

                    System.out.println("\nBuilding added successfully!");
                    building.showBuilding();
                    break;

                case 2:
                    System.out.print("Enter Hospital Name: ");
                    String hospitalName = scanner.nextLine();

                    System.out.print("Enter Hospital Address: ");
                    String hospitalAddress = scanner.nextLine();

                    System.out.print("Enter Number of Floors: ");
                    int hospitalFloors = scanner.nextInt();

                    System.out.print("Enter Number of Beds: ");
                    int numberOfBeds = scanner.nextInt();

                    System.out.print("Enter Monthly Revenue: ");
                    double revenue = scanner.nextDouble();
                    scanner.nextLine();

                    Hospital hospital = new Hospital(hospitalName, hospitalAddress, hospitalFloors, numberOfBeds, revenue);

                    System.out.println("\nHospital added successfully!");
                    hospital.showBuilding();
                    break;

                case 3:
                    System.out.print("Enter Cinema Name: ");
                    String cName = scanner.nextLine();

                    System.out.print("Enter Cinema Address: ");
                    String cAddress = scanner.nextLine();

                    System.out.print("Enter Number of Floors: ");
                    int cFloors = scanner.nextInt();

                    System.out.print("Enter Monthly Revenue: ");
                    double cRevenue = scanner.nextDouble();
                    scanner.nextLine();

                    Cinema cinema = new Cinema(cName, cAddress, cFloors, cRevenue);

                    System.out.println("\nCinema added successfully!");
                    cinema.showBuilding();
                    break;

                case 4:
                    System.out.print("Enter Apartment Name: ");
                    String aName = scanner.nextLine();

                    System.out.print("Enter Apartment Address: ");
                    String aAddress = scanner.nextLine();

                    System.out.print("Enter Number of Floors: ");
                    int aFloors = scanner.nextInt();

                    System.out.print("Enter Monthly Revenue: ");
                    double aRevenue = scanner.nextDouble();
                    scanner.nextLine();

                    Apartment apartment = new Apartment(aName, aAddress, aFloors, aRevenue);

                    System.out.println("\nApartment added successfully!");
                    apartment.showBuilding();
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

            System.out.println();

        } while (option != 5);

        scanner.close();
    }
}
