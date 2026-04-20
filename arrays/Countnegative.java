public class Countnegative {
    public static void main(String[] args) {
        // int arr[]={1,2,3,-4,-5,-6,-3,5,6};
        // int count=0;
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]<0){
        //         count++;
        //     }
        // }
        // System.out.println(count);
        int arr[]={1,2,3,4,5,6,7,8,9};
        int[]odd=new int[arr.length];
        int[]even=new int[arr.length];
        int evenIndex=0;
        int oddIndex=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even[evenIndex++]=arr[i];
            }else{
                odd[oddIndex++]=arr[i];
            }
        }
        for(int i=0;i<evenIndex;i++){
            System.out.println();
        }
    }
}
