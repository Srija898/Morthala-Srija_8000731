package ReflectionProject;

import java.lang.reflect.*;

public class ReflectionDemo {

    public static void main(String[] args)
            throws Exception {

        Class<?> cls = Class.forName("Employee");

        System.out.println("Methods:");

        for(Method m : cls.getDeclaredMethods()) {
            System.out.println(m.getName());
        }

        Object obj =
                cls.getDeclaredConstructor()
                   .newInstance();

        Method method =
                cls.getDeclaredMethod("show");

        method.invoke(obj);
    }
}