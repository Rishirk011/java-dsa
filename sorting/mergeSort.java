
class main{
    public static void main(String[] args) {
        int[] arr = {3,2,4,1,3};
        sorting s1 = new sorting();
        s1.mergeSort(arr,0,arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
}

class sorting{
    public void mergeSort(int[] arr,int low, int high){

        int mid = (low + high)/2;

        if(low >= high)
            return;

        mergeSort(arr,low,mid);
        mergeSort(arr,mid + 1, high);
        merge(arr,low,mid,high);
    }

    public void merge(int[] arr, int low,int mid, int high){

        int[] temp = new int[high - low + 1];

        int left = low;
        int right = mid + 1;
        int idx = 0;

        while( left <= mid && right <= high){

            if(arr[left] < arr[right]){
                temp[idx++] = arr[left++];
            }
            else{
                temp[idx++] = arr[right++];
            }

        }
        while(left <= mid){
            temp[idx++] = arr[left++];
        }
        while(right <= high){
            temp[idx++] = arr[right++];
        }
        for(int i = low; i <= high; i++){
            arr[i] = temp[i - low];
        }
    }
}