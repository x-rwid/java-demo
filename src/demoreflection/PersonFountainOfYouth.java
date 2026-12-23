package demoreflection;

import java.lang.reflect.*;

public class PersonFountainOfYouth {

    void main() throws ReflectiveOperationException {
        var person = new Person("Xurwid", 36);
        IO.println(person);
        Field ageField = Person.class.getDeclaredField("age");
        ageField.setAccessible(true); // deep reflection yoqildi
        int age = (int) ageField.get(person);
        age *= .9;
        ageField.set(person, age);
        IO.println(person);
    }
}
