package demoreflection;

import java.lang.reflect.Field;

public class ArrayListFieldsDemo {
    void main() throws ClassNotFoundException {

        Class<?> arrayListClass = Class.forName("java.util.ArrayList");
        Field[] fields = arrayListClass.getDeclaredFields();
        for (Field field : fields) {
            IO.println("Field: " + field.getName() +
                    " declared in " + field.getDeclaringClass().getSimpleName() +
                    " " + field.accessFlags());
        }
    }
}
