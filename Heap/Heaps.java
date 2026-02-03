import java.util.PriorityQueue;

class Heap {
    static int arr[] = new int[101]; // Increased size to handle 1-based index
    static int size = 0;

    public static void insert(int val) {
        size += 1;
        int index = size;
        arr[index] = val;
        while (index > 1) {
            int parent = index / 2;
            if (arr[parent] < arr[index]) {
                swap(arr, parent, index);
                index = parent;
            } else {
                return;
            }
        }
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void print() {
        for (int i = 1; i <= size; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void delete() {
        if (size == 0) {
            System.out.println("nothing to delete");
            return;
        }

        arr[1] = arr[size];
        size--;

        int i = 1;
        while (i * 2 <= size) {
            int left = i * 2;
            int right = i * 2 + 1;
            int largest = i;
            if (left <= size && arr[left] > arr[largest]) {
                largest = left;
            }
            if (right <= size && arr[right] > arr[largest]) {
                largest = right;
            }
            if (largest != i) {
                swap(arr, i, largest);
                i = largest;
            } else {
                break;
            }
        }
    }

    public static void Heapify_Algo(int arr[], int i, int n) {
        int largest = i;
        int left = i * 2;
        int right = i * 2 + 1;
        if (left <= n && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right <= n && arr[right] > arr[largest]) {
            largest = right;
        }
        if (largest != i) {
            swap(arr, largest, i);
            Heapify_Algo(arr, largest, n);
        }
    }

    public static void Heap_Sort(int arr[], int n) {
        // Build heap (rearrange array)
        for (int i = n / 2; i >= 1; i--) {
            Heapify_Algo(arr, i, n);
        }

        // One by one extract elements
        for (int i = n; i > 1; i--) {
            swap(arr, i, 1);
            Heapify_Algo(arr, 1, i - 1);
        }
    }
}

public class Heaps {
    public static void main(String[] args) {
        Heap H = new Heap();
        H.insert(56);
        H.insert(34);
        H.insert(67);
        H.insert(87);
        H.insert(23);
        H.print();
        System.out.println();
        H.delete();
        H.delete();
        H.print();
        System.out.println();

        int arr[] = {0, 3, 65, 223, 34}; // Including 0 for 1-based index
        int n = arr.length - 1; // Actual heap size
        for (int i = n / 2; i >= 1; i--) {
            H.Heapify_Algo(arr, i, n);
        }
        for (int i = 1; i <= n; i++) {
            System.out.println(arr[i]);
        }
        System.out.println();

        int A[] = {0, 2, 3, 1, 4}; // Including 0 for 1-based index
        H.Heap_Sort(A, A.length - 1);
        for (int i = 1; i < A.length; i++) {
            System.out.println(A[i]);
        }
        System.out.println(6);
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(4);
        pq.add(2);
        pq.add(5);
        pq.add(3);


        System.out.println(pq.peek());
        pq.poll();
    }
}
