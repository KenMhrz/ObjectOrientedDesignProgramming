package Week_6;

public class GradeCalculator {
    public double calculateAverage(int[] grades) {
        int sum = 0;
        for (int g : grades) sum += g;
        return grades.length == 0 ? 0 : (double) sum / grades.length;
    }
}
