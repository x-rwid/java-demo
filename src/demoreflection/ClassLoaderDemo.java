package demoreflection;

public class ClassLoaderDemo {

    void main() {
        IO.println(String.class.getClassLoader());
        IO.println(this.getClass().getClassLoader());
    }
}
