package beanfactory;

public class BeanFactoryDemo {
    // Dependency Injection Framework

    void main() {
        BeanFactory beanFactory = BeanFactory.INSTANCE;

        Message message = beanFactory.getInstanceOf(Message.class, "Salam");
        IO.println("Message = " + message);

        DBService dbService1 = beanFactory.getInstanceOf(DBService.class);
        DBService dbService2 = beanFactory.getInstanceOf(DBService.class);
        IO.println("DBService'ni instance'lari bir xilmi? " + (dbService1 == dbService2));

        MyApplication app = BeanFactory.INSTANCE.getInstanceOf(MyApplication.class);
        IO.println("App DBService yordamida tuzilgan: " + app.isDBServiceSet());
    }
}
