public class LargestInArray {
    public static void main(String[] args) {
        int[] arr = {14, 89, 23, 95, 42};
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Largest element: " + max);
    }
}
