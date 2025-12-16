package Strings;

public class StringIntro {
    public static void stringIntro(){
        String s = "Hello";
        String s1 = "Hello";
        String s2 = new String("Hello");

        System.out.println(s==s1);
        System.out.println(s==s2);

        for (int i =0;i<s2.length();i++){
            System.out.print(s2.charAt(i));
        }
        s2 = s2+"World";
        System.out.println(s2);
    }
    public static void main(String[] args){
        stringIntro();
    }
}
