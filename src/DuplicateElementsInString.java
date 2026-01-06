import java.util.HashSet;
import java.util.Set;

public class DuplicateElementsInString {
    public static void main(String[] args) {
        Set<Character> c = new HashSet<>();
        String str = "Mounikaa";
//        for(char ch : str.toCharArray()){
//            if(!c.add(ch)){
//                System.out.println(ch);
//            }
//        }
        for(int i = 0; i < str.length(); i++){
            for(int j = i+ 1; j < str.length(); j++){
                if(str.charAt(i) == str.charAt(j)){
                    System.out.println(str.charAt(i));
                }
            }
        }
    }
}
