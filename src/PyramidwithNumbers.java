public class PyramidwithNumbers {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int space = i; space < 5; space++)
                System.out.print(" ");
            for (int j = 1; j <= i; j++)
                System.out.print(j);
            for (int j = i - 1; j >= 1; j--)
                System.out.print(j);
            System.out.println();
        }
    }
}
