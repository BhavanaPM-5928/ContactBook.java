import java.util.ArrayList;
import java.util.Scanner;

public class ContactBook {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> numbers = new ArrayList<>();

        while (true) {

            System.out.println("\n===== CONTACT BOOK =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String number = sc.nextLine();

                    names.add(name);
                    numbers.add(number);

                    System.out.println("Contact Added Successfully!");
                    break;

                case 2:

                    if (names.size() == 0) {
                        System.out.println("No Contacts Found!");
                    } else {

                        System.out.println("\n----- CONTACT LIST -----");

                        for (int i = 0; i < names.size(); i++) {
                            System.out.println(
                                (i + 1) + ". " +
                                names.get(i) +
                                " - " +
                                numbers.get(i)
                            );
                        }
                    }
                    break;

                case 3:

                    System.out.print("Enter Name to Search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < names.size(); i++) {

                        if (names.get(i).equalsIgnoreCase(search)) {

                            System.out.println(
                                "Contact Found: " +
                                names.get(i) +
                                " - " +
                                numbers.get(i)
                            );

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Contact Not Found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Name to Delete: ");
                    String delete = sc.nextLine();

                    boolean deleted = false;

                    for (int i = 0; i < names.size(); i++) {

                        if (names.get(i).equalsIgnoreCase(delete)) {

                            names.remove(i);
                            numbers.remove(i);

                            System.out.println("Contact Deleted!");
                            deleted = true;
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Contact Not Found!");
                    }

                    break;

                case 5:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}