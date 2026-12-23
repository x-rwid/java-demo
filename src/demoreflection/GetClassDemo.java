package demoreflection;

import java.util.List;
import java.util.ArrayList;

public class GetClassDemo {

    // Java 22 ni preview feature'si Implicitly Declared Class'laridan foydalaniw
    void main() {
        List<String> list1 = new ArrayList<>();
        IO.println(list1.getClass());
        var list2 = new ArrayList<String>();
        IO.println(list2.getClass());
    }
}
