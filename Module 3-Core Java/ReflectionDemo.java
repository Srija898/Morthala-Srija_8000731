import java.lang.reflect.Method;

class Sample {

    public void show() {
        System.out.println("Method Invoked Using Reflection");
    }
}

public class ReflectionDemo {

    public static void main(String[] args) {

        try {

            Class<?> cls = Class.forName("Sample");

            Object obj =
                    cls.getDeclaredConstructor().newInstance();

            Method[] methods = cls.getDeclaredMethods();

            for (Method m : methods) {
                System.out.println("Method Name: "
                        + m.getName());
            }

            Method method = cls.getDeclaredMethod("show");

            method.invoke(obj);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}