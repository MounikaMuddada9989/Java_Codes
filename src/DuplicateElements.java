import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class DuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 4, 5, 6, 6, 8, 9};
        Set<Integer> set = new HashSet<Integer>();
        for(int num : arr){
            if(set.add(num)){
                System.out.print(num +", ");
            }
        }
//        Set<Integer> set = new HashSet<>();
//        Arrays.stream(arr)
//                .filter(n -> !set.add(n))
//                .forEach(System.out::println);
//======================================
//        for(int i=0;i<arr.length;i++){
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]==arr[j]){
//                    System.out.println(arr[i]);
//                    break;
//                }
//            }
//        }
    }
}
