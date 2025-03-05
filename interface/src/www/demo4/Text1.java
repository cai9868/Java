package www.demo4;

import java.util.Comparator;

class Student1{
    public String name;
    public int age;
    public Student1(String name,int age){
        this.age = age;
        this.name =name;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

class AgeCompartor implements Comparator<Student1> {
    @Override
    public int compare(Student1 o1, Student1 o2) {
        return o1.age-o2.age;
    }
}
class NameCompartor implements Comparator<Student1>{
    @Override
    public int compare(Student1 o1, Student1 o2) {
        return o1.name.compareTo(o2.name);
    }
}
public class Text1 {
    public static void main(String[] args) {
        Student1 student1 = new Student1("zhangsan",10);
        Student1 student2 = new Student1("lier",15);

        AgeCompartor ageCompartor = new AgeCompartor();
        System.out.println(ageCompartor.compare(student2, student1));

        NameCompartor nameCompartor =new NameCompartor();
        System.out.println(nameCompartor.compare(student2, student1));


    }
}
