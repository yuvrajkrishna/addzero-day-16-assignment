public class one {
    public static void main (String args []){
        int arr[] = {1,3,10,15,20,50};
        int key = 20;
        // for(int i = 0 ; i < arr.length ; i++){
        //     if(arr[i] == key){
        //         System.out.println("finded");
        //         return;
        //     }
        // }

        int start = 0 ;
        int end = arr.length - 1 ;
        int runtime = 0; 
        while(start <= end){
            int mid = (start + end)/2;
            if(arr[mid] == key) {
                System.out.println("finded");
                
                return ;
            }
            else if(arr[mid] < key){
                start = mid+1;
                runtime++;
            }
            else if(arr[mid] > key){
                end = mid - 1;
                runtime++;
            }
            
        }

        System.out.println("Not present");

    }
}