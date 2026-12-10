public class RangeSum {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};
        int len = arr.length;

        int[] prefix = new int[len];

        prefix[0] = arr[0];

        for(int i = 1; i < len; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }

        int[][] queries = {
            {1, 3},
            {2, 5},
            {0, 4}
        };

        for(int i = 0; i < queries.length; i++) {

            int L = queries[i][0];
            int R = queries[i][1];

            int sum;

            if(L == 0) {
                sum = prefix[R];
            } else {
                sum = prefix[R] - prefix[L-1];
            }

            System.out.println(sum);
        }
    }
}

    

