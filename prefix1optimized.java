public class prefix1optimized {
    public static void main(String[] args){
        int[] arr = {2, 4, 6, 8, 9};

        int len = arr.length;
        int[] prefixSum = new int[len];
        prefixSum[0] = arr[0];
        for (int i = 1;i < len; i++){
            prefixSum[i] = prefixSum[i-1] + arr[i];
        }
        int L = 1;
        int R = 3;
        int sum;

        if (L == 0){
            sum = prefixSum[R];
        }else{
            sum = prefixSum[R] - prefixSum  [L-1];
        }
        System.out.println(sum);
}
}
