import java.util.Scanner;

public class orderagnosticBS {

    public static int orderAgnosticBinarySearch(int[] arr, int target) {

        int start = 0;
        int end = arr.length - 1;

        // Check if array is ascending or descending
        boolean isAscending = arr[start] < arr[end];

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAscending) {

                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }

            } else {

                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }

            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = {90, 80, 70, 60, 50, 40, 30, 20, 10, 0};

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int ans = orderAgnosticBinarySearch(arr, target);

        if (ans != -1) {
            System.out.println("Element found at index: " + ans);
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}