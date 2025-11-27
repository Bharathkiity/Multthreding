public class RemoveSpaces {
    public static void main(String[] args) {
        String str = "B h a r a t h";
        // String strWithoutSpaces = str.replace(" ", "");
        // System.out.println("String without spaces: " + strWithoutSpaces);

        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                result = result + ch;
            }
        }
        System.out.println("String without spaces: " + result);

    }
}
