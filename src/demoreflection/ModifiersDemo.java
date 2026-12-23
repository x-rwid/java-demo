package demoreflection;

import java.lang.reflect.Modifier;

public class ModifiersDemo {
    static void main() {

        Class<?> s = String.class;
        int modifiers = s.getModifiers();
        IO.println("String final? " + Modifier.isFinal(modifiers));
        IO.println("String abstract? " + Modifier.isAbstract(modifiers));
    }
}
