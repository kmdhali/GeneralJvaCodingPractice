package org.example.prictice_2026;

public class ReverseString {

    private static String reverse_2_pointer(String string){

        char[] chars= string.toCharArray();
        int left=0;
        int right=string.length()-1;

        while(left < right){

            char temp= chars[left];
            chars[left] = chars[right];
            chars[right]= temp;
            left++;
            right--;
        }
        return new String(chars);

    }



    private static String reverse(String string) {

        char[] chars = string.toCharArray();
        System.out.println("string.length() " + string.length());
        //System.out.println("string.length() " + string.length());

        System.out.println("string.length()/2 -> " + string.length() / 2);
        for (int i = 0; i < string.length() / 2; i++) {

            char temp = chars[i];
            chars[i] = chars[string.length() - i - 1];
            chars[string.length() - i - 1] = temp;
            System.out.println(" front -> " + i + " end " + (string.length() - i - 1));

        }
        return new String(chars);

    }



    public static void main(String... argc) {
      //  System.out.println(reverse("abcdef"));
        System.out.println(reverse_2_pointer("abcde"));
    }
}
