public class InnerExample {
    private String outerMessage = "Hello from Outer Class";
    class Inner {
        void displayMessage() {
            System.out.println("Inner Class says: " + outerMessage);
        }
    }
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        InnerExample outer = new InnerExample();
        InnerExample.Inner inner = outer.new Inner();
        inner.displayMessage();
    }

}
