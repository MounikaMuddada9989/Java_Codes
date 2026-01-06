public class MergeWords {
    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "pqrsdf";
        StringBuilder sb = new StringBuilder();
        int l= Math.max(s1.length(), s2.length());
        for(int j=0;j<l;j++){
            if(j<s1.length()){
                sb.append(s1.charAt(j));
            }
            if(j<s2.length()){
                sb.append(s2.charAt(j));
            }
        }
       System.out.println(sb);
    }
}
