package demo1;
class Person implements Cloneable{
    public String name;
    public int age;

    public Person( String name,int age)
    {
         this.age = age;
         this.name =name;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return name + " "+age;
    }
}
public class Text {
    public static void main(String[] args) throws CloneNotSupportedException {
        Person person = new Person("zhangsan",18);
        Person person1 = new Person("lier",20);

        Person person2 =(Person)person.clone();
        System.out.println(person);
        System.out.println(person2);
    }
}
