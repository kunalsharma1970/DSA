public class binarySearch {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int element=40;
        int low=0;
        int high=arr.length-1;
        int result=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==element){
                result=mid;
                break;
            }else if(arr[mid]>element){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        if(result!=-1){
            System.out.println(result);
        }else{
            System.out.println("Element not found");
        }
    }
}
