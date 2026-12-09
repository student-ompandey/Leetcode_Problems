class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int n = nums.length;
        for(int arr : nums){
            pq.offer(arr);

            if(pq.size()>k){
            pq.poll();
        }
        }

        

        
        return pq.peek();
    }
}