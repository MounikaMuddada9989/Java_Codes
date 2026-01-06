public class FindAllSubStrings {
    public static void main(String[] args) {
        String str = "Mounika";
        int n= str.length();
        int count= n*(n+1) /2;
        System.out.println("Total Count : " + count);
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                System.out.print(str.substring(i,j) +" ");
            }
        }
    }
}
