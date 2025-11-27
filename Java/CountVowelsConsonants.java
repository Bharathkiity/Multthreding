public class CountVowelsConsonants {
    public static void main(String[] args) {
        String str="bharath";
        int vowel=0;
        int constants=0;
        for(int i=0;i<str.length();i++){
            char ch =str.charAt(i); 
            if(ch=='a' || ch== 'e' || ch=='i' || ch=='o' || ch=='u' ||
            ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                vowel++;
            } else {
                constants++;
            }

        }
                    System.out.println("Number of vowels: "+vowel);
            System.out.println("Number of consonants: "+constants);
    }
}
