public class linearSearch {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int element=45;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                System.out.println(i);
                found=true;
                break;
            }
       }
        if(!found){
            System.out.println("element nott found");
        }
    }
}
