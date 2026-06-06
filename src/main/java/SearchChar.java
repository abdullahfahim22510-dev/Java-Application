import java.util.Scanner;

public class SearchChar {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String fullName = input.nextLine();

        boolean found = false;

        for (int i = 0; i < fullName.length(); i++) {
            char searchChar = fullName.charAt(i);

            if (searchChar == 'A' || searchChar == 'a') {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Character  found.");
        }
        else System.out.println("Character is not found");

    }
}