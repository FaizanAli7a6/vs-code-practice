import java.util.ArrayList;
import java.util.Arrays;
public class arrswap {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println(java.util.Arrays.toString(arr));

        swap(arr, 1, 3);
        swap(arr, 0, 4);
        swap(arr, 2, 2);
        swap(arr, 0, 0);
        swap(arr, 4, 4);
        swap(arr, 1, 1);
        
        
       ArrayList<Integer> list = new ArrayList<>();
        for (int i : arr) { 
            list.add(100 - i);
            list.add(i * 2); 
        }     
        System.out.println(java.util.Arrays.toString(arr));
        System.out.println(list);   
    }
        static void swap(int[] arr, int i, int j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        
    }

