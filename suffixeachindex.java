public class suffixeachindex {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 3;

        int sum = 0;

        for(int i = k; i < arr.length; i++) {
            sum += arr[i];
        }

        System.out.println("Suffix Sum: " + sum);
    }
}
    

