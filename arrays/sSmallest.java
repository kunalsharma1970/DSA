public class sSmallest {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int smallest=Integer.MAX_VALUE;
        int sSmallest=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                sSmallest=smallest;
                smallest=arr[i];
            }
           else if(arr[i]<sSmallest&&arr[i]!=smallest){
                sSmallest=arr[i];
            }
        }
        if(sSmallest!=Integer.MAX_VALUE){
            System.out.println("second smallest is:"+sSmallest);
        }else{
            System.out.println("no second smallest found");
        }
    }
}
