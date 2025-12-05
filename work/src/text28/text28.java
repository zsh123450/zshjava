package text28;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class text28 {
    public static void main(String[] args) {
        // 创建Person对象列表
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("Alice", 25));
        personList.add(new Person("Bob", 20));
        personList.add(new Person("Charlie", 30));
        personList.add(new Person("David", 22));

        System.out.println("排序前的列表：");
        for (Person p : personList) {
            System.out.println(p);
        }

        // 使用Comparator按年龄升序排序
        Collections.sort(personList, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                // 按年龄升序：p1.age - p2.age（降序则反过来）
                return Integer.compare(p1.getAge(), p2.getAge());
            }
        });

        // 或使用Lambda表达式简化（Java 8+）
        // Collections.sort(personList, (p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()));

        System.out.println("\n按年龄升序排序后的列表：");
        for (Person p : personList) {
            System.out.println(p);
        }
    }
}
