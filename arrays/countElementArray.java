public class countElementArray {
    public static void main(String[] args) {
        int arr[]={10,10,10,20,20,20,30};
        int element=30;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                count++;
            }
        }
         System.out.println(count);
       
    }
}
