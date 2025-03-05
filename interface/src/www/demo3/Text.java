package www.demo3;

interface A{
    void textA();
}
interface B extends A{
    void textB();
}
class C implements B{
    @Override
    public void textB() {

    }

    @Override
    public void textA() {

    }
}
public class Text {
}
