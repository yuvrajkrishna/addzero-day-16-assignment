public class three {
    public static void main(String[] args) {
        int arr[] = {1,2,3,2,1,4};
        for(int i = 0 ; i < arr.length ; i++){
            boolean isdup = false;
            boolean isexist = false; 
            for(int k = 0 ; k < i; k++){
                if(arr[k] == arr[i]){
                    isexist = true;
                    break;
                }
            }
            if(!isexist){
                for(int j = 0 ; j < arr.length ; j++){
                if(i!=j && arr[i] == arr[j]){
                    isdup = true;
                    break;
                }
            }
            }
            if(isdup){
                System.out.println(arr[i]);
            }
        }
    }
}
