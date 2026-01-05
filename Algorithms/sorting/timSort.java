package Java.Algorithms.sorting;

class TimS {
    final int RUN = 32;

    private void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private void mergeSort(int[] arr, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right;  

        int[] leftArr = new int[leftSize];
        int[] rightArr = new int[rightSize];  

        for (int i = 0; i < leftSize; i++)
            leftArr[i] = arr[left + i];
        
        for (int j = 0; j < rightSize; j++)
            rightArr[j] = arr[mid + 1 + j];
        
        int l = 0, r = 0, i = left;

        while (l < leftSize && r < rightSize) {
            if (leftArr[l] <= rightArr[r]) {
                arr[i++] = leftArr[l++];
            } else {
            arr[i++] = rightArr[r++];
        }
    }

        while (l < leftSize) {
            arr[i++] = leftArr[l++];
        }
        
        while (r < rightSize) {
            arr[i++] = rightArr[r++];
        }
    }


    void timSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i += RUN) {
            insertionSort(arr, i, Math.min(i + RUN - 1, n - 1)); 
        }
        
        for (int size = RUN; size < n; size = size * 2) {
            for (int left = 0; left < n; left += 2 * size) {
                int mid = left + size - 1;
                int right = Math.min(left + 2 * size - 1, n - 1);
                
                if (mid < right) {
                    mergeSort(arr, left, mid, right);
                }
            }
        }
    }

}


public class timSort{
    public static void main(String[] args) {
        int[] arr = {5, 21, 7, 23, 19, 10, 2, 15, 6, 8};

        TimS sort = new TimS();

        sort.timSort(arr);
        
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

    }

}