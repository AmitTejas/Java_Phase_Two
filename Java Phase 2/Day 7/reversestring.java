import java.util.Stack;
public class reversestring{
    static String reverse(String text){
        Stack<Character> s=new Stack<>();
        for(char c: text.toCharArray()) s.push(c);
        StringBuilder ans=new StringBuilder();
        while(!s.isEmpty()) ans.append(s.pop());
            return ans.toString();
    }
    public static void main(String[] args){
        System.out.println(reverse("hello"));
    }
}