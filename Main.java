import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        VehicleDAO vehicleDAO = new VehicleDAO();
        DriverDAO driverDAO = new DriverDAO();
        DeliveryDAO deliveryDAO = new DeliveryDAO();
        AdminDAO adminDAO = new AdminDAO();

        int choice;

        // LOGIN SYSTEM

        System.out.println("\n===== ADMIN LOGIN =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        boolean loginStatus = adminDAO.login(username, password);

        if(loginStatus) {

            System.out.println("\nLogin Successful!");

        } else {

            System.out.println("\nInvalid Username or Password");

            return;
        }

        // MENU STARTS HERE

        do {

            System.out.println("\n===== LOGISTICS MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Delete Vehicle");

            System.out.println("5. Add Driver");
            System.out.println("6. View Drivers");
            System.out.println("7. Search Driver");
            System.out.println("8. Delete Driver");

            System.out.println("9. Add Delivery");
            System.out.println("10. View Deliveries");
            System.out.println("11. Search Delivery");
            System.out.println("12. Delete Delivery");

            System.out.println("13. Update Vehicle");
            System.out.println("14. Update Driver");
            System.out.println("15. Update Delivery");

            System.out.println("16. View Pending Deliveries");
            System.out.println("17. View Delivered Deliveries");

            System.out.println("18. View Dashboard");

            System.out.println("19. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.nextLine();

                    System.out.print("Enter Vehicle Type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter Capacity: ");
                    int capacity = sc.nextInt();

                    if(capacity <= 0) {

                        System.out.println("Invalid Capacity");

                        break;
                    }
                    sc.nextLine();

                    System.out.print("Enter Fuel Type: ");
                    String fuel = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    Vehicle v = new Vehicle(
                            number,
                            type,
                            capacity,
                            fuel,
                            status
                    );

                    vehicleDAO.addVehicle(v);

                    break;

                case 2:

                    vehicleDAO.viewVehicles();

                    break;

                case 3:

                    System.out.print("Enter Vehicle ID to Search: ");

                    int searchId = sc.nextInt();
                    sc.nextLine();

                    vehicleDAO.searchVehicle(searchId);

                    break;

                case 4:

                    System.out.print("Enter Vehicle ID to Delete: ");

                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    vehicleDAO.deleteVehicle(deleteId);

                    break;

                case 5:

                    System.out.print("Enter Driver Name: ");
                    String name = sc.nextLine();
                    if(name.isEmpty()) {

    System.out.println("Name Cannot Be Empty");

    break;
}

                    System.out.print("Enter License Number: ");
                    String license = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();
                    if(phone.length() != 10) {

                    System.out.println("Phone Number Must Be 10 Digits");

                        break;
                    }

                    System.out.print("Enter Experience: ");
                    int experience = sc.nextInt();

                    if(experience < 0) {

                    System.out.println("Invalid Experience");

                        break;
                    }
                    sc.nextLine();

                    Driver d = new Driver(
                            name,
                            license,
                            phone,
                            experience
                    );

                    driverDAO.addDriver(d);

                    break;

                case 6:

                    driverDAO.viewDrivers();

                    break;

                case 7:

                    System.out.print("Enter Driver ID to Search: ");

                    int searchDriverId = sc.nextInt();
                    sc.nextLine();

                    driverDAO.searchDriver(searchDriverId);

                    break;

                case 8:

                    System.out.print("Enter Driver ID to Delete: ");

                    int deleteDriverId = sc.nextInt();
                    sc.nextLine();

                    driverDAO.deleteDriver(deleteDriverId);

                    break;

                case 9:

                    System.out.print("Enter Source Location: ");
                    String source = sc.nextLine();

                    System.out.print("Enter Destination Location: ");
                    String destination = sc.nextLine();

                    System.out.print("Enter Delivery Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String deliveryStatus = sc.nextLine();
                    

                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();

                    System.out.print("Enter Driver ID: ");
                    int driverId = sc.nextInt();
                    sc.nextLine();

                    Delivery delivery = new Delivery(
                            source,
                            destination,
                            date,
                            deliveryStatus,
                            vehicleId,
                            driverId
                    );

                    deliveryDAO.addDelivery(delivery);

                    break;

                case 10:

                    deliveryDAO.viewDeliveries();

                    break;

                case 11:

                    System.out.print("Enter Delivery ID to Search: ");

                    int searchDeliveryId = sc.nextInt();
                    sc.nextLine();

                    deliveryDAO.searchDelivery(searchDeliveryId);

                    break;

                case 12:

                    System.out.print("Enter Delivery ID to Delete: ");

                    int deleteDeliveryId = sc.nextInt();
                    sc.nextLine();

                    deliveryDAO.deleteDelivery(deleteDeliveryId);

                    break;

                case 13:

                    System.out.print("Enter Vehicle ID: ");
                    int updateVehicleId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Vehicle Number: ");
                    String updateNumber = sc.nextLine();

                    System.out.print("Enter Vehicle Type: ");
                    String updateType = sc.nextLine();

                    System.out.print("Enter Capacity: ");
                    int updateCapacity = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Fuel Type: ");
                    String updateFuel = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String updateStatus = sc.nextLine();

                    Vehicle updateVehicle = new Vehicle(
                            updateNumber,
                            updateType,
                            updateCapacity,
                            updateFuel,
                            updateStatus
                    );

                    updateVehicle.setVehicleId(updateVehicleId);

                    vehicleDAO.updateVehicle(updateVehicle);

                    break;

                case 14:

                    System.out.print("Enter Driver ID: ");
                    int updateDriverId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Driver Name: ");
                    String updateDriverName = sc.nextLine();

                    System.out.print("Enter License Number: ");
                    String updateLicense = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String updatePhone = sc.nextLine();

                    System.out.print("Enter Experience: ");
                    int updateExperience = sc.nextInt();
                    sc.nextLine();

                    Driver updateDriver = new Driver(
                            updateDriverName,
                            updateLicense,
                            updatePhone,
                            updateExperience
                    );

                    updateDriver.setDriverId(updateDriverId);

                    driverDAO.updateDriver(updateDriver);

                    break;

                case 15:

                    System.out.print("Enter Delivery ID: ");
                    int updateDeliveryId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Source Location: ");
                    String updateSource = sc.nextLine();

                    System.out.print("Enter Destination Location: ");
                    String updateDestination = sc.nextLine();

                    System.out.print("Enter Delivery Date: ");
                    String updateDate = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String updateDeliveryStatus = sc.nextLine();

                    System.out.print("Enter Vehicle ID: ");
                    int updateVehicleDeliveryId = sc.nextInt();

                    System.out.print("Enter Driver ID: ");
                    int updateDriverDeliveryId = sc.nextInt();
                    sc.nextLine();

                    Delivery updateDelivery = new Delivery(
                            updateSource,
                            updateDestination,
                            updateDate,
                            updateDeliveryStatus,
                            updateVehicleDeliveryId,
                            updateDriverDeliveryId
                    );

                    updateDelivery.setDeliveryId(updateDeliveryId);

                    deliveryDAO.updateDelivery(updateDelivery);

                    break;

                case 16:

                    deliveryDAO.viewPendingDeliveries();

                    break;

                case 17:

                    deliveryDAO.viewDeliveredDeliveries();

                    break;

                case 18:

                    System.out.println("\n===== ADMIN DASHBOARD =====");

                    System.out.println("Total Vehicles: " +
                            vehicleDAO.getVehicleCount());

                    System.out.println("Total Drivers: " +
                            driverDAO.getDriverCount());

                    System.out.println("Total Deliveries: " +
                            deliveryDAO.getDeliveredDeliveryCount());

                    System.out.println("Pending Deliveries: " +
                            deliveryDAO.getPendingDeliveryCount());

                    System.out.println("Delivered Deliveries: " +
                            deliveryDAO.getDeliveredDeliveryCount());

                    break;

                case 19:

                    System.out.println("Exiting System...");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 19);

        sc.close();
    }
}
