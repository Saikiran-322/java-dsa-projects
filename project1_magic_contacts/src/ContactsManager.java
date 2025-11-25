import java.util.Scanner;

public class ContactsManager {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        //Step-1: Store contacts (Names only for now)
        String[] contacts = new String[5];
        int count = 0;

        while (true) { 
            System.out.println("\n1. Add contact");
            System.out.println("2. Search Contact");
            System.out.println("3. View all contacts");
            System.out.println("4. Exit");
            System.out.println("Choose: ");


            int choice = sc.nextInt();
            sc.nextLine(); //clear Buffer
            
            switch (choice) {
                
                case 1:
                    if (count < contacts.length) {
                        System.out.println("Enter contact name: ");
                        contacts[count] = sc.nextLine();
                        count++;
                        System.out.println("Contact added!");
                    } else {
                        System.out.println("Contact List full!");
                    }
                    break;

                case 2:
                    System.out.println("Enter name to search: ");
                    String searchName = sc.nextLine();
                    boolean found = false;


                    for (int i = 0; i < count; i++) {
                        if (contacts[i].equalsIgnoreCase(searchName)) {
                            System.out.println("Found at position " + (i + 1));
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Contact not found!");
                    }
                    break;


                case 3:
                    System.out.println("\nAll Contacts:");
                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + " . " + contacts[i]);
                    }
                    break;

                case 4:
                    System.out.println("Exiting.....");
                    System.exit(0);
            }
        }}



    }
