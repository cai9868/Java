public class text {
//    public static void main(String[] args) {
//        System.out.println("hello world");
    //}
    private String name;
    private int age;
    public  text()
    {
    }
    public text(String name,int age){
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
}
class Teacher extends text
{
    private int WorkNumber;

    public int getWorkNumber() {
        return WorkNumber;
    }

    public Teacher() {
        super(); // 调用父类无参构造
        this.WorkNumber=0;
    }
    public Teacher(String name, int age,int WorkNumber) {
        super(name, age);
        this.WorkNumber = WorkNumber;
    }
    public static void main(String[] args) {
        Teacher teacher1 = new Teacher("张三",30,40);
        System.out.println(teacher1.getAge());
        System.out.println(teacher1.WorkNumber);
    }
}


