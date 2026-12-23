package demoreflection;

import java.util.HashSet;
import java.util.Set;

public class SetClassDemo {

    static void main() {

        Set<String> s = new HashSet<String>();
        Class<?> c = s.getClass();
        IO.println("class: " + c);
    }
}
