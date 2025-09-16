package isInteger;

import java.util.Scanner;

public class IsInteger {

    public static boolean isInteger(String str) {
        return isInteger(str, 10);
    }

    public static boolean isInteger(String str, int index) {
        if (str.isEmpty()) return false;
        for (int i = 0; i < str.length(); i++) {
            if (i == 0 && str.charAt(i) == '-') {
                if (str.length() == 1) return false;
            else continue;
        }
        if (Character.digit(str.charAt(i),index) < 0) return false;
    }
    return true;
}

    public static void main(String[] args) {
        System.out.println(isInteger("hello" ));

    }

//    Given a string, determine if it is an integer. For example the
//    string “123” is an integer, but the string “hello” is not.
//
//    It is an integer if all of the characters in the string are digits.
//
//    Return true if it is an integer, or false if it is not.
//

}
