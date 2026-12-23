package demoreflection;

import java.util.List;
import java.util.Iterator;
import java.util.function.Consumer;

public class MethodsOnIteratorCalling {

    void main() throws ReflectiveOperationException {
        var iterator = List.of("Salam", "Dev", "Java").iterator();
        var forEachRemainingMethod = Iterator.class.getMethod(
                "forEachRemaining", Consumer.class);
        Consumer<?> println = IO::println;
        forEachRemainingMethod.invoke(iterator, println);
    }
}
