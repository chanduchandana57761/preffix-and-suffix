class prefixSum{
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};

        int len = arr.length;
        int[] prefixSum = new int[len];
        prefixSum[0] = arr[0];
        for (int i = 1;i < len; i++){
            prefixSum[i] = prefixSum[i-1] + arr[i];
        }
        for(int i = 0; i < len; i++){
            System.out.print(prefixSum[i]+"");
        }
    }
}

//tc-o(n)
//sc-O(n)