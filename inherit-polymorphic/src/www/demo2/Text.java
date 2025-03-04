package www.demo2;


class Shape{
    public void draw(){
        System.out.println("画一个图形");
    }
}
class Rect extends Shape{
    @Override
    public void draw() {
        System.out.println("矩形");
    }
}

class Triangle extends Shape{
    @Override
    public void draw() {
        System.out.println("三角形");
    }
}
class Cycle extends Shape{
    @Override
    public void draw() {
        System.out.println("圆形");
    }
}

public class Text {
    public static void main(String[] args) {
        Shape[] shapes = {new Cycle(), new Rect(), new Cycle(), new Rect(), new Triangle()};
        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}