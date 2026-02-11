import java.util.PriorityQueue;

public class KthMaxMin {
    public static int[] kthMaxMin(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>();
        for (int v : arr) {
            minHeap.offer(v);
            if (minHeap.size() > k) minHeap.poll();
            maxHeap.offer(-v);
            if (maxHeap.size() > k) maxHeap.poll();
        }
        int kthMax = minHeap.peek();
        int kthMin = -maxHeap.peek();
        return new int[]{kthMax, kthMin};
    }
}
