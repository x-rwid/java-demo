package demomethodhandles;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class InvokeExactDemo {

    void main() throws Throwable {

        MethodHandles.Lookup lookup = MethodHandles.lookup();

        MethodType replaceMethodType = MethodType.methodType(String.class, char.class, char.class);
        MethodHandle replaceMethodHandle = lookup.findVirtual(String.class, "replace", replaceMethodType);

        String result = (String) replaceMethodHandle.invokeExact("dummy", 'd', 'm');

        IO.println("natija: " + result);
    }
}
