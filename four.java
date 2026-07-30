public class four {
    public static void main(String[] args) {

        int[] arr = {1,2,3,2,1,4};
        int sum = 5;

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == sum) {
                    System.out.println("Present");
                    return;
                }
            }
        }

        System.out.println("Not Present");
    }
}