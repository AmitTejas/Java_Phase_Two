class maxsumsubarray{
    public static void main(String[] args){
        int[] arr={1,2,3,4,2,3,1,4,12,4};
        int k=5;
        int sum=0;
        int start=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        int max=sum;
        for(int i=k;i<arr.length;i++){
            sum+=arr[i]-arr[i-k];
            max=Math.max(sum,max);
            start = i-k+1;
        }
        System.out.println(max);
        for (int i = start; i < start+k; i++) {
            System.out.print(arr[i] + " ");
        }
}
}