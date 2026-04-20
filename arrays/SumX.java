public class SumX {
    public static void main(String[] args) {
        // using two pointer which works on only sorted array.
        int arr[]={1,3,4,5,6,8,9,10};
        int target=7;
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            if((arr[left]+arr[right])==target){
                System.out.println(arr[left]+" "+arr[right]);
                left++;
                right--;
            }else if((arr[left]+arr[right])>target){
                right--;
            }else{
                left++;
            }
        }
    }
}
