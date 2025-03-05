package www.demo4;
//表示当前类可以进行比较
class Student implements Comparable<Student>{
    public String name;
    public int age;
    public Student(String name,int age){
        this.age = age;
        this.name =name;
    }

    @Override
    public int compareTo(Student o) {

        return this.age - o.age;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
public class Text {
    public static void main(String[] args) {
        Student student1 = new Student("zhangsan",10);
        Student student2 = new Student("lier",15);
        System.out.println(student1.compareTo(student2));

    }
}
