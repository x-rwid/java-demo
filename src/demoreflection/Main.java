package demoreflection;

import java.util.function.Supplier;

public class Main {
    class User {}

    void main() {
        var key = new Object() {}; // anonymous class
        Class<?> thisClass = this.getClass();
        Class<?> anonymousClass = key.getClass();
        Class<?> enclosingClassOfAnonymous = anonymousClass.getEnclosingClass();

        Supplier<String> supplier = () -> "Hello";
        Class<?> lambdaClass = supplier.getClass();

        IO.println("Bu class:                               " + thisClass);
        IO.println("Main'ni enclosing class'i:              " + thisClass.getEnclosingClass());
        IO.println("User'ni enclosing class'i:              " + User.class.getEnclosingClass());
        IO.println("User'ni declaring class'i:              " + User.class.getDeclaringClass());
        IO.println("Anonymous class:                        " + anonymousClass);
        IO.println("Anonymous'ni enclosing class'i:         " + anonymousClass.getEnclosingClass());
        IO.println("Anonymous'ni declaring class'i:         " + anonymousClass.getDeclaringClass());
        IO.println("Lambda Expression'ni enclosing class'i: " + lambdaClass.getEnclosingClass());
        IO.println("Lambda Expression'ni declaring class'i: " + lambdaClass.getDeclaringClass());
    }
}
