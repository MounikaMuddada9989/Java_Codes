import java.util.Arrays;

public class StringReverse {
    public static void main(String[] args) {
        String str ="Mounika Muddada";
//        String rev="";
//        for(int i=0;i<str.length();i++){
//            rev=str.charAt(i)+rev;
//        }
//        System.out.println(rev);
        String[] words=str.split(" ");
        String result="";
        for(String word:words){
            String rev="";
            for(int i=0;i<word.length();i++){
                rev=word.charAt(i)+rev;
            }
            result+=rev+" ";
        }
        System.out.println(result);
    }
}
