class Solution {
    public int findKthLargest(int[] arr, int k) {
      PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        
        // step 1
        for(int i=0; i<arr.length; i++){
            pq.add(arr[i]);
        
        // step 2
            if(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();
    }
}