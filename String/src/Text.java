import java.util.Locale;

public class Text {
    public static boolean isNumorchar(char ch)
    {
        if (ch>='0' && ch<='9'|| ch>='a'&&ch<='z')
        {
            return true;
        }
        return false;
    }
    public static boolean isPalindrome(String s)
    {
        s= s.toLowerCase();
        int i = 0;
        int j = s.length()-1;
        while(i<j)
        {
            while(i<j&&!isNumorchar(s.charAt(i)))
            {
                i++;
            }
            while(i<j&&!isNumorchar(s.charAt(j)))
            {
                j--;
            }
            if(s.charAt(i)==s.charAt(j))
            {
                i++;
                j--;
            }
            else {
                return false;
            }
        }
        return  true;
    }
    public static void main(String[] args) {

    }
    public static void main1(String[] args)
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
