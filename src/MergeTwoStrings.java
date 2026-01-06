import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeTwoStrings {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));
        List<Integer> list2 = List.of(10,11,12,13);
        List<Integer> mergedList= Stream.concat(list.stream(),list2.stream())
                .collect(Collectors.toList());
        System.out.println(mergedList);

    }
}
