public class Uni {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,1,5,4};
        int i=0;
        int j=i+1;
        while(j<arr.length){
            if(arr[i]==arr[j]){
                System.out.println(arr[i]);
                i++;
                j++;
            }else{
                j++;
            }
        }
    }
    
}
