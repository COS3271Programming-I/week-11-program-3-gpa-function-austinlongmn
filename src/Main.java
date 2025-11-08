import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Main {

  static final int MAX_CLASSES = 100;
  static final Map<String, Double> gradeMapping = getGradeMapping();

  static double computeGPA(double[] grades, double[] credits) {
    double gradePoints = 0;
    double totalCredits = 0;

    for (int i = 0; i < grades.length; i++) {
      gradePoints += grades[i] * credits[i];
      totalCredits += credits[i];
    }

    return gradePoints / totalCredits;
  }

  public static void main(String[] args) {
    double[] credits = new double[MAX_CLASSES];
    double[] grades = new double[MAX_CLASSES];

    String userInput;
    try (Scanner scanner = new Scanner(System.in)) {
      for (int i = 0; i < MAX_CLASSES; i++) {
        // Enter number of credits
        System.out.print(
          "Enter the number of credits of the class or quit to quit: "
        );
        userInput = scanner.nextLine();

        if (userInput.matches("[Qq]uit")) {
          break;
        }

        try {
          credits[i] = Integer.parseInt(userInput);
        } catch (NumberFormatException e) {
          System.err.println("You must enter a valid integer.");
          continue;
        }

        // Enter grade
        while (true) {
          System.out.print("Enter the grade you got: ");
          userInput = scanner.nextLine();

          Double result = gradeMapping.get(userInput.toUpperCase());
          if (result != null) {
            grades[i] = result;
            break;
          } else {
            System.err.println("You must enter a grade, such as A or B+.");
          }
        }

        // Notify user so they aren't surprised
        if (i == MAX_CLASSES - 1) {
          System.out.println("Max classes reached.");
        }
      }
    }

    System.out.format("Your GPA is %.2f.\n", computeGPA(grades, credits));
  }

  static Map<String, Double> getGradeMapping() {
    Map<String, Double> result = new HashMap<>(12);
    result.put("A", 4.00);
    result.put("A-", 3.67);
    result.put("B+", 3.33);
    result.put("B", 3.00);
    result.put("B-", 2.67);
    result.put("C+", 2.33);
    result.put("C", 2.00);
    result.put("C-", 1.67);
    result.put("D+", 1.33);
    result.put("D", 1.00);
    result.put("D-", 0.67);
    result.put("F", 0.00);

    return result;
  }
}
