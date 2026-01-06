import java.util.Arrays;

public class ADD1AtEnd {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 3, 5};
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 1) {
                arr[j] = arr[i];
                j++;
            }
        }
        while (j < arr.length) {
            arr[j] = 1;
            j++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
