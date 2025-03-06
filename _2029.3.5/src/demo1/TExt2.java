package demo1;
class OuterClass{
    public int a = 1;


    class InterClass{
        public int data3 = 3;
        private int data4 = 4;

        public void text()
        {
            System.out.println("Interclass::text()");
        }
    }
    public void text()
    {
        System.out.println("Outerclass::text()");
    }
}
public class TExt2 {
    public static void main(String[] args) {
        OuterClass outerClass =new OuterClass();
        OuterClass.InterClass interClass =outerClass.new InterClass();
        interClass.text();
        outerClass.text();
    }
}
