import java.util.Arrays;

public class bulitinstring {
    public static void main(String[] args) {
        String str="";
        String[] fruits = { "apple", "banana", "cherry" };
        String[] strArray = { "apple", "banana", "cherry" };
        System.out.println(Arrays.toString(strArray));
        System.out.println(fruits.length);
        System.out.println(fruits[0]);
        System.out.println(Arrays.toString(fruits));
        // reverse this fruits array
        for (int i = fruits.length; i<= 0; i++) {
            System.out.println(fruits[i]);
        }
    }
}
