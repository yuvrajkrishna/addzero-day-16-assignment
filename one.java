public class one {
    public static void main (String args []){
        int arr[] = {1,3,10,15,20,50};
        int key = 20;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == key){
                System.out.println("finded");
                return;
            }
        }
        System.out.println("Not present");
    }
}