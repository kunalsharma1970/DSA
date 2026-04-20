public class copyArray {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50,60};
        int[]temp=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            temp[i]=arr[i];
            System.out.println(temp[i]);
        }
        
    }
}
