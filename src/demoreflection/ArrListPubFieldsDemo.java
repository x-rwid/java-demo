package demoreflection;

import java.lang.reflect.Field;

public class ArrListPubFieldsDemo {
    void main() throws ClassNotFoundException {

        Class<?> arrayListClass = Class.forName("java.util.ArrayList");
        Field[] fields = arrayListClass.getFields();
        IO.println("Public fields for ArrayList: " + fields.length);
    }
}
