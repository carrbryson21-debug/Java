
// Family History Manager
// Import modules used
import java.util.ArrayList;
import java.util.Scanner;


// Makes a public class called Main
public class FamilyMemoryManager {
    public static void main(String[] args) {

        // This makes the array used
        ArrayList<String> Familyinfo = new ArrayList<>();

        // Makes the scanner object used to detect keyboard input
        Scanner input = new Scanner(System.in);

        // Makes a while loop that runs this code constantly
        while (true) {

            // This section displays the opening message and options
            System.out.println("Hi welcome to the Family History Manager listed below are some options for what you can do");
            System.out.println("1: add New Family and Memory:");
            System.out.println("2: delete Family and Memory:");
            System.out.println("3: check family Memories:");
            System.out.println("4: Quit");

            String user_input = input.nextLine();

            // This section runs through the options in if and else if

            if (user_input.equals("1")) {

                System.out.println("okay To add new family and a memory simply type out the information in this format family name: memory: and date:");

                String family_answer = input.nextLine();

                Familyinfo.add(family_answer);

                System.out.println("Memory Saved !!");

            }

            else if (user_input.equals("2")) {

                // Displays all memories with their index numbers
                for (int i = 0; i < Familyinfo.size(); i++) {
                    System.out.println(i + ": " + Familyinfo.get(i));
                }

                // Checks if there are any memories to delete
                if (Familyinfo.isEmpty()) {

                    System.out.println("There are no memories to delete.");

                }

                else {

                    System.out.println("Enter the number of the memory you want to delete:");

                    int delete_memory = input.nextInt();
                    input.nextLine();

                    // Checks if the number entered is a valid index
                    if (delete_memory >= 0 && delete_memory < Familyinfo.size()) {

                        Familyinfo.remove(delete_memory);

                        System.out.println("Memory Deleted!");

                    }

                    else {

                        System.out.println("Invalid memory number!");

                    }

                }

            }

            else if (user_input.equals("3")) {

                System.out.println("These are the memories present:");

                System.out.println(Familyinfo);

            }

            else if (user_input.equals("4")) {

                System.out.println("You have exited the Family History Manager");

                break;

            }

            else {

                System.out.println("Invalid Command Try Again");

            }

        }

        // Closes the input object
        input.close();

    }
}
