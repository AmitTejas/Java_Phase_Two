import java.util.Stack;
public class reversearray{
    static int[] reverse(int[] text){
        Stack<Integer> s=new Stack<>();
        for(int c: text) s.push(c);
        int[] ans = new int[text.length];
         for(int i = 0; i < text.length; i++) ans[i] = s.pop();
            return ans;
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4};
        int[] rev=reverse(arr);
        for(int x : rev) {
            System.out.print(x + " ");
        }
    }
}