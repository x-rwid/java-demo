package demobeanfactory;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public enum BeanFactory {
    INSTANCE;

    private final ConcurrentMap<Class<?>, Object> registry = new ConcurrentHashMap<>();

    public <T> T getInstanceOf(Class<T> beanClass, Object... arguments) {
        try {
            // beanClass'da @Singleton annotation'ni check qiliw
            if (beanClass.isAnnotationPresent(Singleton.class)) {

                // registry beanClass'ni instance'iga ega ekanini check qiliw
                if (registry.containsKey(beanClass)) {
                    return (T) registry.get(beanClass);
                }

                // beanClass'ni yangi instance'ini tuziw
                T bean = instantiateBeanClass(beanClass, arguments);

                // registry bu instance'ni qo'wiw
                // putIfAbsent() method ConcurrentMap interface'ni case'ida atomic
                registry.putIfAbsent(beanClass, bean);

                // map'da joylangan qiymatni qaytariw
                // bu bowqa bo'liwi mumkin
                return (T) registry.get(beanClass);
            } else {
                T bean = instantiateBeanClass(beanClass, arguments);
                return bean;
            }
        } catch (NoSuchMethodException | InvocationTargetException |
                 InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private <T> T instantiateBeanClass(Class<T> beanClass, Object[] arguments)
            throws NoSuchMethodException, InstantiationException,
            IllegalAccessException, InvocationTargetException {

        Class<?>[] argumentsClasses =
                Arrays.stream(arguments).map(Object::getClass).toArray(Class<?>[]::new);
        Constructor<T> beanConstructor = beanClass.getConstructor(argumentsClasses);

        // construct'langan bean
        T bean = beanConstructor.newInstance(arguments);

        // bean'ni field'larini oliw
        Field[] fields = beanClass.getDeclaredFields();

        // @Inject annotation'ni declare'laydigan field'larni filter'law
        Field[] injectableFields =
                Arrays.stream(fields)
                        .filter(field -> field.isAnnotationPresent(Inject.class))
                        .toArray(Field[]::new);

        for (Field injectableField : injectableFields) {
            // bu field'ni class'ini oliw va BeanFactory yordamida bu class'ni instance'ini tuziw
            Class<?> fieldClass = injectableField.getType();
            Object fieldValue = BeanFactory.INSTANCE.getInstanceOf(fieldClass);

            // bu field'ni bu qiymatga set qiliw
            injectableField.setAccessible(true);
            injectableField.set(bean, fieldValue);
        }
        return bean;
    }
}
