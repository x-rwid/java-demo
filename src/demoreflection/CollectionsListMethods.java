package demoreflection;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class CollectionsListMethods {

    void main() throws ReflectiveOperationException {
        var pi = "3141592653589793".chars()
                .map(i -> i - '0')
                .boxed().collect(Collectors.toList());
        IO.println(pi);
        for (var method : Collections.class.getMethods()) {
            if (method.getReturnType() == void.class
                    && method.getParameterCount() == 1
                    && method.getParameterTypes()[0] == List.class) {
                IO.println("Calling " + method.getName() + "()");
                method.invoke(null, pi);
                IO.println(pi);
            }
        }
    }
}
