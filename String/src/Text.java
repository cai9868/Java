public class Text {
    public static void main(String[] args)
    {
//        String str1 = "";
//        System.out.println(str1.length());
//        System.out.println(str1.isEmpty());
//        String str2 = null;
//
//        System.out.println(str2.isEmpty());
//
    String s1 = new String("abc");
    String s2 = new String("ABC");
    System.out.println(s1.compareTo(s2));
    System.out.println(s1.compareToIgnoreCase(s2));
    StringBuilder stringBuilder =new StringBuilder("hello");
    stringBuilder.reverse();
        System.out.println(stringBuilder);


    }



}
