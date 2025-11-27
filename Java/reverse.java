public class reverse {
            String str="bharath";

    public static void main(String[] args) {
        reverse obj=new reverse();
            String rev="";
            for(int i=obj.str.length()-1;i>=0;i--){
            rev=rev+obj.str.charAt(i);
            System.out.println("Reversed string is: "+rev);

        }
            
    }
}
