//Q5.

interface Greeting {
    void sayHello();
}
public class Main {
    public static void main(String[] args) {
        Greeting greet = new Greeting() {
            public void sayHello() {
                System.out.println("Hello! Welcome to Java Programming.");
            }
        };
        greet.sayHello();
    }
}
