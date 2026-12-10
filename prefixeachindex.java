public class prefixeachindex {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 3;

        int sum = 0;

        for(int i = 0; i <= k; i++) {
            sum += arr[i];
        }

        System.out.println("Prefix Sum: " + sum);
    }
}
    
