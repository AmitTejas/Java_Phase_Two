public class createarr{
    public static void main(String[] args) {
        int[] num={10,23,30,40,50};
        for(int i=0;i<num.length;i++){
            System.out.println(num[i]+" ");
        }

        System.out.println();

        for(int i=num.length-1;i>=0;i--){
            System.out.println(num[i]+" ");
        }

        System.out.println(java.util.Arrays.toString(num));
        
        for(int nums:num){
            System.out.println(nums);
        }
        int sum=0;
        for(int i=0;i<num.length;i++){
            sum=num[i]+sum;
        }
        System.out.println("Sum of array elements: "+sum);
    
        int largest = num[0];
        int smallest = num[0];
        for(int i=1;i<num.length;i++){
            if(num[i]>largest){
                largest=num[i];
            }
            if(num[i]<smallest){
                smallest=num[i];
            }
        }
        System.out.println("Largest element in the array: "+largest);
        System.out.println("Smallest element in the array: "+smallest);
        int odd=0;
        int even=0;
        for(int i=0;i<num.length;i++){
            if(num[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Number of even elements in the array: "+even);
        System.out.println("Number of odd elements in the array: "+odd);
    }
}