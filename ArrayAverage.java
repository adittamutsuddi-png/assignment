public class ArrayAverage {
    public static void main(String[] args) {
        double[] arr = {10, 20, 30, 40, 50};
        double sum = 0;

        for (double num : arr) {
            sum += num;
        }
        double average = sum / arr.length;
        System.out.println("Average: " + average);
    }
}
