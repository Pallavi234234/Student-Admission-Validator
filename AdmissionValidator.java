import java.util.ArrayList;

public class AdmissionValidator {

    public void checkAge(int age)
            throws InvalidAgeException {

        if (age < 17 || age > 25) {
            throw new InvalidAgeException(
                "Age must be between 17 and 25."
            );
        }
    }

    public void checkMarks(double marks)
            throws InvalidMarksException {

        if (marks < 50 || marks > 100) {
            throw new InvalidMarksException(
                "Marks must be between 50 and 100."
            );
        }
    }

    public void checkCategory(String category)
            throws InvalidCategoryException {

        String c = category.trim().toUpperCase();

        if (!c.equals("GENERAL") &&
            !c.equals("OBC") &&
            !c.equals("SC") &&
            !c.equals("ST")) {

            throw new InvalidCategoryException(
                "Invalid category entered."
            );
        }
    }

    public ArrayList<String> validateApplicant(
            Applicant applicant) {

        ArrayList<String> errors = new ArrayList<>();

        try {
            checkAge(applicant.getAge());
        } catch (InvalidAgeException e) {
            errors.add(e.getMessage());
        }

        try {
            checkMarks(applicant.getMarks());
        } catch (InvalidMarksException e) {
            errors.add(e.getMessage());
        }

        try {
            checkCategory(applicant.getCategory());
        } catch (InvalidCategoryException e) {
            errors.add(e.getMessage());
        }

        return errors;
    }
}