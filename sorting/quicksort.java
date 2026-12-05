//space complexity:O(n log n)
//time complexity: O(log n)
//

class main{
    public static void main(String[] args) {
        int[] arr = {5,1,8,6,4,2,7,9,3};
        sorting s1 = new sorting();
        s1.qs(arr,0,arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
}

class sorting{

    public int partition(int[] arr,int low,int high){

        int pivot = arr[low];
        int i = low;
        int j = high;

        while(i < j){

            while(arr[i] <= pivot && i <= high - 1){
                i++;
            }

            while(arr[j] > pivot && j > low){
                j--;
            }

            if(i < j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[j];
        arr[j] = arr[low];
        arr[low] = temp;
        return j;
    }

    public void qs(int[] arr,int low,int high){
        if(low < high){
            int pIndex = partition(arr,low,high);
            qs(arr,low,pIndex - 1);
            qs(arr,pIndex + 1, high);
        }
    }

    private void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

}



