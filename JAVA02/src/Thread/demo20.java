package Thread;

class MyBlockingQueue{
    private String[] data = new String[1000];
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public void put(String elem) throws InterruptedException {
        synchronized (this){
            while(size==data.length){

              this.wait();


            }
            data[tail]=elem;
            tail++;
            if(tail == data.length)
            {
                tail =0;
            }
            size++;
            this.notify();
        }

    }
    public String take() throws InterruptedException {
        synchronized (this){
            if(size==0){
                this.wait();


            }
            String ret = data[head];
            head++;
            size--;
            if(head == data.length)
            {
                head = 0;
            }
            this.notify();
            return ret;
        }


    }
}
public class demo20 {
    public static void main(String[] args) {

    }
}
