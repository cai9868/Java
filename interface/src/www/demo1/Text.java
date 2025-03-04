package www.demo1;

interface Shape{
    //默认public static final修饰的
    int a =1;
    void draw();
}
class Rect implements Shape{
    @Override
    public void draw() {
        System.out.println("矩形");
    }
}
public class Text {
    Shape shape1 = new Rect();

}
