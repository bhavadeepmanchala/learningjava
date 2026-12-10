package miscellaneous;
import java.util.Random;
import java.lang.StringBuffer;

public class RandonString {

    public static void main(String[] args) {
        int n = 40;
        String name  = generate(n);
        System.out.println(name);
    }
    static String generate(int size) {

        StringBuffer string = new StringBuffer(size);
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            int randomChar = 97 + (int) (random.nextFloat() * 26);
            string.append((char) randomChar);
        }
        return string.toString();
    }

}