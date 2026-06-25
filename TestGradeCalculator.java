public class TestGradeCalculator {
        public static void main(String[] args) {
        int testScore = 85;

        SimpleGradeCalculator calculator = new SimpleGradeCalculator(testScore);

        calculator.calculateGrade();

        System.out.println("Score: " + testScore + " -> Grade: " + calculator.getLetterGrade());

        testScore = 72; // reassigning the local variable
        calculator = new SimpleGradeCalculator(testScore);
        calculator.calculateGrade();
        System.out.println("Score: " + testScore + " -> Grade: " + calculator.getLetterGrade());
    }
}
