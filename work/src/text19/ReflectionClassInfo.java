package text19;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ReflectionClassInfo {
    public static void main(String[] args) {
        getClassInfo(TestClass.class);
    }

    public static void getClassInfo(Class<?> clazz) {
        // 获取所有字段
        System.out.println("===== 字段信息 =====");
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            String modifiers = Modifier.toString(field.getModifiers());
            String type = field.getType().getSimpleName();
            String name = field.getName();
            System.out.println(modifiers + " " + type + " " + name);
        }

        // 获取所有方法
        System.out.println("\n===== 方法信息 =====");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            String modifiers = Modifier.toString(method.getModifiers());
            String returnType = method.getReturnType().getSimpleName();
            String name = method.getName();
            Class<?>[] paramTypes = method.getParameterTypes();
            StringBuilder params = new StringBuilder();
            for (int i = 0; i < paramTypes.length; i++) {
                params.append(paramTypes[i].getSimpleName());
                if (i < paramTypes.length - 1) params.append(", ");
            }
            System.out.println(modifiers + " " + returnType + " " + name + "(" + params + ")");
        }
    }
}
