public class StackExample {
    public static void main(String[] args) {
        System.out.println("Enter is main class");
        callMethodA();
        System.out.println("main method is calling");
    }

    public static void callMethodA(){
        System.out.println("Enter in method A");
        callMethodB();
        System.out.println("method A is calling");

    }

    public static void callMethodB() {
        System.out.println("Enter in method B");
        System.out.println("method B is calling");
    }
}
