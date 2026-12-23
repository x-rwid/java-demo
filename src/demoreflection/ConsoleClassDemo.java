package demoreflection;

public class ConsoleClassDemo {

    static void main() {
        Class<?> c = System.console().getClass();
        IO.println("class: " + c);
    }
}
