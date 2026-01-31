package StringPrefix;
import java.util.Scanner;
import java.util.stream.IntStream;

public class StringPrefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        int len1 = str1.length();
        int len2 = str2.length();

        if (len1 <= len2){// ili <
            int flag = 1;
            for (int i = 0; i < len1; i++) {
                if (str1.charAt(i) != str2.charAt(i)){
                    flag = -1;
                    break;
                }
            }
            if (flag == 1){
                System.out.println("String 1 really is a prefix of string 2!");
            }
            else{
                System.out.println("String 1 is not a prefix of string 2!");
            }
        }
        else{
            System.out.println("String 1 is longer than string 2 => it cannot be a prefix!");
        }
    }

    //SO STREAMS----------------------------------------------------------------------

    public static boolean isPrefix(String str1, String str2){
        if (str1.length() > str2.length()){
            return false;
        }
        else{
            return IntStream.range(0, str1.length()).allMatch(i -> str1.charAt(i) == str2.charAt(i));
        }
    }
}
