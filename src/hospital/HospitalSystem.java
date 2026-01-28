package hospital;


import java.util.Scanner;

public class HospitalSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HospitalQueue<Patient> hospitalQueue = new HospitalQueue<>();

        while(true) {
            System.out.println("\n===== HOSPITAL QUEUE SYSTEM =====");
            System.out.println("1. Add patient to queue");
            System.out.println("2. Call next patient");
            System.out.println("3. Show current patient");
            System.out.println("4. List all patients");
            System.out.println("5. Update patient illness");
            System.out.println("6. Remove patient by ID");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    if(hospitalQueue.containsId(id)) {
                        System.out.println("Patient with this ID already exists.");
                        break;
                    }
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter illness: ");
                    String illness = scanner.nextLine();
                    System.out.print("Is emergency patient? (yes/no): ");
                    String isEmergency = scanner.nextLine();
                    if(isEmergency.equalsIgnoreCase("yes")) {
                        System.out.print("Enter priority level: ");
                        int priority = scanner.nextInt();
                        scanner.nextLine();
                        hospitalQueue.addFirst(new EmergencyPatient(id, name, illness, priority));
                    } else {
                        hospitalQueue.add(new Patient(id, name, illness));
                    }
                    System.out.println("Patient added.");
                    break;

                case 2:
                    Patient next = hospitalQueue.remove();
                    if(next == null) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Next patient: " + next);
                    }
                    break;

                case 3:
                    Patient current = hospitalQueue.peek();
                    if(current == null) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Current patient: " + current);
                    }
                    break;

                case 4:
                    hospitalQueue.listAll();
                    break;

                case 5:
                    System.out.print("Enter patient ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new illness: ");
                    String newIllness = scanner.nextLine();
                    if(hospitalQueue.updateIllness(updateId, newIllness)) {
                        System.out.println("Patient updated.");
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter patient ID to remove: ");
                    int removeId = scanner.nextInt();
                    scanner.nextLine();
                    if(hospitalQueue.removeById(removeId)) {
                        System.out.println("Patient removed.");
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

