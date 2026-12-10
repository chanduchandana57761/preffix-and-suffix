
public class Product {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8};
        int len = arr.length;
        int pivot = -1;

        for(int k = 0; k < len; k++) {

            int leftProduct = 1;
            int rightProduct = 1;

            pivot = k;

            for(int i = 0; i < len; i++) {

                if(i < pivot) {
                    leftProduct = leftProduct * arr[i];

                } else if(i > pivot) {
                    rightProduct = rightProduct * arr[i];
                }
            }

            int product = leftProduct * rightProduct;

            System.out.println(product);
        }
    }
}
