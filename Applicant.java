public class Applicant {

    private String name;
    private int age;
    private double marks;
    private String category;

    public Applicant(String name, int age,
                     double marks, String category) {

        this.name = name;
        this.age = age;
        this.marks = marks;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    public String getCategory() {
        return category;
    }
}