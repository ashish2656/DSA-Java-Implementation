import java.util.Collections;
import java.util.PriorityQueue;

public class Heaps_Question_One {
    public static int kth_smallest_integer(int arr[], int k) {


        PriorityQueue<Integer> pq = new PriorityQueue<>(k, Collections.reverseOrder());

        // Add the first k elements to the heap
        for (int num : arr) {
            pq.offer(num); // Add the current number to the max-heap

            // If the size of the heap exceeds k, remove the largest element
            if (pq.size() > k) {
                pq.poll();
            }
        }

        return pq.peek(); // The k-th smallest element
    }





    public static void main(String[] args) {
        int arr[] = {4, 3, 6, 2, 3, 6};
        System.out.println("Kth Smallest Integer using heap: " + kth_smallest_integer(arr, 5));
    }
}
