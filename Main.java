import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   STUDENT ADMISSION VALIDATOR");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        Applicant applicant =
            new Applicant(name, age, marks, category);

        AdmissionValidator validator =
            new AdmissionValidator();

        ArrayList<String> errors =
            validator.validateApplicant(applicant);

        System.out.println("\n----- ADMISSION REPORT -----");
        System.out.println("Name: " + applicant.getName());
        System.out.println("Age: " + applicant.getAge());
        System.out.println("Marks: " + applicant.getMarks());
        System.out.println("Category: " + applicant.getCategory());

        if (errors.isEmpty()) {
            System.out.println("\nAdmission Eligible!");
            System.out.println("All conditions are satisfied.");
        } else {
            System.out.println("\nAdmission Not Eligible!");
            System.out.println("Problems Found:");

            for (String error : errors) {
                System.out.println("- " + error);
            }

            System.out.println("Total Errors: " + errors.size());
        }

        sc.close();
    }
}