import java.util.*;
class revpalin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String rev = "";
        int left = 0, right = str.length() - 1;
        while (left <= right) {
            rev += str.charAt(right);
            right--;
        }
        if (rev.equals(str)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}