public class Missing {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int n=5;
        int totalSum=(n*(n+1)/2);
        int arrSum=0;
        for(int i=0;i<arr.length;i++){
            arrSum +=arr[i];
        }
        int missing=totalSum-arrSum;
        System.out.println(missing);
    }
}
