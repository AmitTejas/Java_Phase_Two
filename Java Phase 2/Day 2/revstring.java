public class revstring{
    public static void main(String[] args){
        char[] s="hello".toCharArray();
        int left=0,right=s.length-1;
        while(left<right){
            char temp=s[left];
            s[left++]=s[right];
            s[right--]=temp;
        }
        System.out.println(new String(s));
    }
}