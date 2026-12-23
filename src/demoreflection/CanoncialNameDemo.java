package demoreflection;

public class CanoncialNameDemo {

    void main() throws ClassNotFoundException {
        Class<?> arrayList = Class.forName("java.util.ArrayList");
        IO.println("Canonical name: " + arrayList.getCanonicalName());
    }
}
