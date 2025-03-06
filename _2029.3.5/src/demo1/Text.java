package demo1;
class Money implements Cloneable{
    public double m = 19.9;

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
class Person implements Cloneable{
    public String name;
    public int age;

    public Person( String name,int age)
    {
         this.age = age;
         this.name =name;
    }
    Money money =new Money();

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Person tep =(Person) super.clone();
        tep.money=(Money) this.money.clone();
        return tep;
    }

    @Override
    public String toString() {
        return name + " "+age;
    }

}
public class Text {
    public static void main(String[] args) throws CloneNotSupportedException {
        Person person = new Person("zhangsan",18);


        Person person2 =(Person)person.clone();
        System.out.println(person.money.m);
        System.out.println(person2.money.m);
        System.out.println("============");
        person.money.m = 29.9;
        System.out.println(person.money.m);
        System.out.println(person2.money.m);
    }
}
