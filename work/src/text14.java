import java.util.Arrays;
public class text14 {
    public static <T extends Comparable<T>> T findMax(T[] array) {
        // 处理数组为null的情况
        if (array == null) {
            throw new IllegalArgumentException("数组不能为null");
        }
        // 处理数组为空的情况
        if (array.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }

        T max = array[0]; // 初始化最大值为第一个元素
        for (int i = 1; i < array.length; i++) {
            // 若当前元素大于max，则更新max
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        // 测试Integer数组
        Integer[] intArray = {3, 1, 4, 1, 5, 9, 2, 6};
        System.out.println("Integer数组最大值：" + findMax(intArray));

        // 测试String数组
        String[] strArray = {"apple", "banana", "cherry", "date"};
        System.out.println("String数组最大值：" + findMax(strArray));

        // 测试Double数组
        Double[] doubleArray = {1.2, 3.4, 0.5, 2.7};
        System.out.println("Double数组最大值：" + findMax(doubleArray));

        // 测试自定义类型数组（如Person）
        Person[] personArray = {
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 20)
        };
        System.out.println("Person数组最大值（按年龄）：" + findMax(personArray));
    }

    // 自定义类型：实现Comparable接口
    static class Person implements Comparable<Person> {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // 按年龄比较大小
        @Override
        public int compareTo(Person other) {
            return Integer.compare(this.age, other.age);
        }

        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
    }
}
