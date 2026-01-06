public class Singleton {

    // Step 1: create static instance variable
    private static Singleton obj=null;

    // Step 2: private constructor
    private Singleton() {
    }

    // Step 3: public method to get instance
    public static synchronized Singleton getInstance() {
        if (obj == null) {
            obj = new Singleton();
        }
        return obj;
    }
}
