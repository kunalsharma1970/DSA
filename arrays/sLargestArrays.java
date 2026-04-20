public class sLargestArrays {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int largest=arr[0];
        int sLargest=-1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>largest){
                sLargest=largest;
                largest=arr[i];
            }
            if(arr[i]>sLargest&&arr[i]!=largest){
                sLargest=arr[i];
            }
        }
        if(sLargest!=-1){
            System.out.println("sLargest element is:"+sLargest);
        }else{
            System.out.println("no second largest found");
        }
    }
}
