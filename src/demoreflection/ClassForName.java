package demoreflection;

public class ClassForName {

    void main() throws ClassNotFoundException {
        var console = System.console();
        String className = console.readLine("Class nomini kirtin: ");
        IO.println(Class.forName(className));
    }
}
