package miscellaneous;
import java.lang.StringBuffer;

public class String_Buffer {
    public static void main(String[] args) {
        StringBuffer sb  = new StringBuffer();
        //type 2
        StringBuffer sb2 = new StringBuffer("Bhavaddep");
        //type 3
        StringBuffer sb3 = new StringBuffer(89);
        //methods
        System.out.println(sb2);
        sb2.append("Manchala");
        System.out.println(sb2);
        sb2.replace(1,4,"hello");
        System.out.println(sb2);
        String str = sb2.toString();
        sb2.reverse();
        System.out.println(sb2);
        System.out.println(sb2.capacity());
        //prints some size (as we performed som operations)
        System.out.println(sb.capacity());
        //prints default size(16) as it is not initialised
    }
}
