import java.util.Arrays;
import java.util.Scanner;
public class revarr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array: " + Arrays.toString(arr));

        reverse(arr);

        System.out.println("Reversed array: " + Arrays.toString(arr));
        System.out.println("______________________________");   

        int maximum = max(arr);
        System.out.println("Maximum element in the array: " + maximum);
        System.out.println("zubair is noobda");

        sc.close();
    }

    static void reverse(int[] arr) {//functipon to reverse the array
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    static void swap(int[] arr, int i, int j) {//function to swap two elements in the array
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    static int max(int[] arr) {//function to find the maximum element in the array
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}

