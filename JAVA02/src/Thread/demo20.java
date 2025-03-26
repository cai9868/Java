package Thread;

class MyBlockingQueue{
    private String[] data = new String[1000];
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public void put(String elem){
        if(size==data.length){
            return;

        }
        data[tail]=elem;
        tail++;
        if(tail == data.length)
        {
            tail =0;
        }
        size++;
    }
    public String take(){
        if(size==0){
            return null;

        }
        String ret = data[head];
        head++;
        size--;
        if(head == data.length)
        {
            head = 0;
        }
        return ret;

    }
}
public class demo20 {
    public static void main(String[] args) {

    }
}
