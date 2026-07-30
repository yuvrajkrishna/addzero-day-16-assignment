public class two {
    public static void main(String[] args) {
        
        int arr[] = {1,2,3,2,1,4};

        for(int i = 0 ; i < arr.length ; i++){
            boolean isunique = true;
            for(int j = 0 ; j < arr.length ; j++){
                if(i != j && arr[i] == arr[j]){
                    isunique = false;
                    break;
                }
            }
            if(isunique){
                System.out.println(arr[i]);
            }
        }
        
    }
}
