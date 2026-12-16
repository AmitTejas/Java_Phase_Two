import java.util.Stack;
class LC682{
    static int calPoints(String[] operations) {
        Stack<Integer> s=new Stack<>();
        for(String op:operations){
            if(op.equals("C")) s.pop();
            else if(op.equals("D")) s.push(2*s.peek());
            
            else if(op.equals("+")){
                int last=s.pop();
                int sum=last+s.peek();
                s.push(last);
                s.push(sum);
                System.out.println("last: "+last);
                System.out.println("sum: "+sum);
            }
            else s.push(Integer.parseInt(op));
            System.out.println("-----------------");
            System.out.println("op: "+op);
            System.out.println("stack: "+s);
        }
        int total=0;
        for(int x:s) total+=x;
        return total;
    }
    public static void main(String[] args) {
        String[] str={"5","2","C","D","+"};
        int n=calPoints(str);
        System.out.println(n);
    }
}//20, 1047, 682, 844, 1544, 2390, 232, 496, 739, 901, 