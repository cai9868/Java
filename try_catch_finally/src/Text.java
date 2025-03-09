public class Text {
    public static void main(String[] args) {
        try{
            int[] array=null;
            System.out.println(array.length);
        }catch(NullPointerException e){
            System.out.println("捕获到一个空指针异常");

        }finally{
            System.out.println("这里执行了finally");
        }
    }
}
