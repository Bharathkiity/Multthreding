public class Palindrome {
    public static void main(String[] args) {
    Palindrome.palindromeString("madam");
    Palindrome.palindromeNumber(121);

    }
    //using string palidrome
    public static void palindromeString(String str) {
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }
        if(reverse.equals(str)){
            System.out.println(str + " is a palindrome.");
        } else {
            System.out.println(str + " is not a palindrome.");
        }
    }
    //palidrome number
    public static void palindromeNumber(int num) {
    int originalNum = num;
    int reverse = 0;
    while(num!=0){
        int digit =num%10;
        reverse=reverse*10+digit;
        num=num/10;
    }
    if(originalNum==reverse){
        System.out.println(originalNum + " is a palindrome.");
    } else {
        System.out.println(originalNum + " is not a palindrome.");


    }
}
}