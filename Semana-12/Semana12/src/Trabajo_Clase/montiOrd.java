package Trabajo_Clase;
import java.util.Arrays;
public class montiOrd {
	
	public static void heapSort(int[] array) {
	    int n = array.length;
	    // Build max heap
	    for (int i = n / 2 - 1; i >= 0; i--) {
	        heapify(array, n, i);
	    }
	    // Extract elements from heap
	    for (int i = n - 1; i > 0; i--) {
	        int temp = array[0];
	        array[0] = array[i];
	        array[i] = temp;
	        heapify(array, i, 0);
	    }
	}  // array = [3, 9, 10, 27, 38, 43, 82]
	public static void heapify(int[] array, int size, int root) {
	    int largest = root;
	    int left = 2 * root + 1;
	    int right = 2 * root + 2;
	    if (left < size && array[left] > array[largest]) {
	        largest = left;
	    }
	    if (right < size && array[right] > array[largest]) {
	        largest = right;
	    }
	    if (largest != root) {
	        int temp = array[root];
	        array[root] = array[largest];
	        array[largest] = temp;
	        heapify(array, size, largest);
	    }
	}

	public static void main(String[] args) {
		int[] xA={-5,7,-5,8,4,3,1,8,9,0,8,9,14,7,-5,4,1,0,19,49,-8};
		System.out.println(Arrays.toString(xA));
		heapSort(xA);
		System.out.println(Arrays.toString(xA));
	}
}
