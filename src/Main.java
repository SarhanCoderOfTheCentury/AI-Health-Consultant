import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws SQLException {
        Scanner scanner = new Scanner(System.in);

        int choice;
        do {
            System.out.println("Menu");
            System.out.println("1. Register a Patient");
            System.out.println("2. Take Consultancy");
            System.out.println("3. View Patient");
            System.out.println("0. Exit");


            System.out.println("Choose an option from the menu");
            choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter name: ");
                        scanner.nextLine();
                        String name = scanner.nextLine();
                     System.out.println("Enter age: ");
                        int age = scanner.nextInt();
                        DatabaseManager.registerPatient(name, age);
                        String patientID;

                    }
                    case 2 -> {
                        System.out.println("Patient ID:");
                        int patientID = scanner.nextInt();
                        scanner.nextLine();

                        if(DatabaseManager.patientExists(patientID)){
                            System.out.println("Enter symptoms");
                            String symptoms = scanner.nextLine();
                            String advice = AIHelper.getAdvice(symptoms);
                            DatabaseManager.addConsultation(patientID, symptoms, advice);
                            System.out.println("AI Advice: \n" + advice);
                        }
                        else{
                            System.out.println("Patient ID doesn't exist");
                        }
                    }
                    case 3 -> {
                        System.out.println("Enter Patient ID:");
                        int patientID = scanner.nextInt();
                        DatabaseManager.viewPatient(patientID);
                    }
                    case 0 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice!");

                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } while (choice != 0);
        scanner.close();
    }
}
