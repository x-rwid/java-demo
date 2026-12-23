package demoreflection;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

public class BoxFieldTypeDemo {
    void main() throws NoSuchFieldException {

        Box<String> box = new Box<>("Salam");
        Class<?> boxClass = box.getClass();
        Field tField = boxClass.getDeclaredField("t");
        Type type = tField.getGenericType();
        IO.println("type = " + type);
    }
}
