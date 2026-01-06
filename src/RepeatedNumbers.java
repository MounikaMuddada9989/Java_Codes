import java.util.Arrays;

public class RepeatedNumbers {
    public static void main(String[] args) {
        int[] arr={2, 4, 3, 6, 3, 7, 8};
        for(int i=0;i<arr.length;i++){
            boolean flag=false;
            for(int j=1;j<i;j++){
                if(i != j && arr[i]==arr[j]){
                   //System.out.println(arr[i]);
                    flag=true;
                    break;
                }
            }
            if(!flag){
                System.out.print(arr[i] + " ");
            }
        }

    }
}
