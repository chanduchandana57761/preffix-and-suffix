public class Update {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int len = arr.length;

        int index = 2;
        int newValue = 10;

        arr[index] = newValue;

    
        int[] prefix = new int[len];

        prefix[0] = arr[0];

        for(int i = 1; i < len; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }

      
        for(int i = 0; i < len; i++) {
            System.out.print(prefix[i] + " ");
        }
    }
}
    

