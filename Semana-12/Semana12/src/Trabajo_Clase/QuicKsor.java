package Trabajo_Clase;
import java.util.Arrays;
public class QuicKsor {
	public class QuickSort {
		public static void quickSort(int[] arr, int low, int high) {
		    if (low < high) {
		        int pivotIdx = partition(arr, low, high);
		        quickSort(arr, low, pivotIdx - 1);
		        quickSort(arr, pivotIdx + 1, high);
		    }
		}  // array = [3, 9, 10, 27, 38, 43, 82]
		public static int partition(int[] arr, int low, int high) {
		    int pivot = arr[high];
		    int i = low - 1;
		    for (int j = low; j < high; j++) {
		        if (arr[j] <= pivot) {
		            i++;
		            int temp = arr[i];
		            arr[i] = arr[j];
		            arr[j] = temp;
		        }
		    }
		    int temp = arr[i + 1];
		    arr[i + 1] = arr[high];
		    arr[high] = temp;
		    return i + 1;
		}
		public static void main(String[] args) {
			int[] xA={-5,7,-5,8,4,3,1,8,9,0,8,9,14,7,-5,4,1,0,19,49};
			System.out.println(Arrays.toString(xA));
			quickSort(xA,0,19);
			System.out.println(Arrays.toString(xA));
		}
	}
}
