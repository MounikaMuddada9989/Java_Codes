import java.util.Arrays;

public class LargestElement {
    public static void main(String[] args) {
        int[] arr = new int[] {1,2,3,11,4,5,6,7,5,3,8,9,10};
//        int Largest = Integer.MIN_VALUE;
//        int second = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i] > Largest){
//                second = Largest;
//                Largest = arr[i];
//            }else if(arr[i] > second && arr[i] != Largest){
//                second = arr[i];
//            }
//        }
//        System.out.println(Largest);
//        System.out.println(second);
//====================================================
//        for(int i=0;i<arr.length;i++){
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]>arr[j]){
//                    int temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                }
//            }
//        }
 //===================================
//        Arrays.sort(arr);
//        System.out.println(Arrays.toString(arr));
//        System.out.println(arr[arr.length - 1]);
//        System.out.println(arr[arr.length - 2]);

 //=============================================
 int largest= Arrays.stream(arr).max().getAsInt();
 int second= Arrays.stream(arr)
         .filter(n -> n != largest)
         .max()
         .getAsInt();
        System.out.println(largest);
        System.out.println(second);
    }
}
