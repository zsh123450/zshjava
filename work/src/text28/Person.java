package text28;

public class Person {
    private String name;
    private int age;

    // 构造方法
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter方法
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // 重写toString，方便输出
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
