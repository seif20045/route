import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        int[][] grades = new int[5][3];

        String[] subjects = {"Java", "Database", "Math"};

        for (int i = 0; i < 5; i++) {

            System.out.print("Enter student name: ");
            names[i] = input.nextLine();

            System.out.println("Enter grades for " + names[i]);

            for (int j = 0; j < 3; j++) {

                do {
                    System.out.print(subjects[j] + ": ");
                    grades[i][j] = input.nextInt();

                    if (grades[i][j] < 0 || grades[i][j] > 100) {
                        System.out.println("Invalid grade.");
                    }

                } while (grades[i][j] < 0 || grades[i][j] > 100);
            }

            input.nextLine();
        }

        int choice;

        do {

            System.out.println("===== Student Grade Management =====");
            System.out.println("1. Show All Students names");
            System.out.println("2. Show all Students grades in each subject");
            System.out.println("3. Search Student by name");
            System.out.println("4. Count Passed Students");
            System.out.println("5. Show Subject Average and Highest Grade");
            System.out.println("0. Exit");
            System.out.println("====================================");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nAll Students:");

                    for (int i = 0; i < 5; i++) {
                        System.out.println(names[i]);
                    }

                    break;

                case 2:

                    System.out.println("\nStudents Grades:");

                    for (int i = 0; i < 5; i++) {

                        System.out.println("\nStudent: " + names[i]);

                        for (int j = 0; j < 3; j++) {
                            System.out.println(subjects[j] + ": " + grades[i][j]);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter student name to search: ");
                    String searchName = input.nextLine();

                    boolean found = false;

                    for (int i = 0; i < 5; i++) {

                        if (names[i].equalsIgnoreCase(searchName)) {

                            System.out.println("Student Found: " + names[i]);

                            for (int j = 0; j < 3; j++) {
                                System.out.println(subjects[j] + ": " + grades[i][j]);
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    int passedStudents = 0;

                    for (int i = 0; i < 5; i++) {

                        double average = 0;

                        for (int j = 0; j < 3; j++) {
                            average += grades[i][j];
                        }

                        average /= 3;

                        if (average >= 50) {
                            passedStudents++;
                        }
                    }

                    System.out.println("Number of Passed Students: " + passedStudents);

                    break;

                case 5:

                    for (int j = 0; j < 3; j++) {

                        int total = 0;
                        int highest = grades[0][j];

                        for (int i = 0; i < 5; i++) {

                            total += grades[i][j];

                            if (grades[i][j] > highest) {
                                highest = grades[i][j];
                            }
                        }

                        double average = total / 5.0;

                        System.out.println("\nSubject: " + subjects[j]);
                        System.out.println("Average: " + average);
                        System.out.println("Highest Grade: " + highest);
                    }

                    break;

                case 0:

                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("Invalid option.");
            }

        } while (choice != 0);

        input.close();
    }
}
