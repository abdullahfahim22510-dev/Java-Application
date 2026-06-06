import java.util.Scanner;

public class Average {

    public static void main(String[] args) {

        int numStudents = 3;
        int numCourses = 4;

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= numStudents; i++) {

            double total = 0;

            System.out.println("Student " + i);

            for (int j = 1; j <= numCourses; j++) {

                System.out.print("Enter score of course " + j + ": ");
                double score = sc.nextDouble();

                total += score;
            }

            double average = total / numCourses;

            System.out.println("Average of Student " + i + " = " + average);
            System.out.println("---------------------");
        }

        sc.close();
    }
}