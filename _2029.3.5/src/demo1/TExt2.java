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
class Out{
    public int data1 =1;
    private int data2 =2;
    public  static int data5 =5;

    static class In{
        public int data3 =3;
        private int data4 =4;

        public void text()
        {
            Out oUt = new Out();

            System.out.println("Int::text()");
            System.out.println(oUt.data1);
            System.out.println(oUt.data2);
            System.out.println(data3);
            System.out.println(data4);
            System.out.println(data5);

        }
    }
    public void text()
    {
        System.out.println("Out::text()");
    }
}
public class TExt2 {
    public static void main(String[] args) {
        Out.In in = new Out.In();
        in.text();;
    }
    public static void main1(String[] args) {
        OuterClass outerClass =new OuterClass();
        OuterClass.InterClass interClass =outerClass.new InterClass();
        interClass.text();
        outerClass.text();
    }
}
