package demoreflection;

import java.util.Iterator;
import java.util.stream.Stream;

public class MethodsOnIterator {

    void main() {
        Stream.of(Iterator.class.getMethods())
                .forEach(IO::println);
    }
}
