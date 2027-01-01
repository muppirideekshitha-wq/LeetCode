class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[][] sortedTasks = new int[n][3];
        
        for (int i = 0; i < n; i++) {
            sortedTasks[i][0] = tasks[i][0];
            sortedTasks[i][1] = tasks[i][1];
            sortedTasks[i][2] = i;
        }
        
        Arrays.sort(sortedTasks, (a, b) -> Integer.compare(a[0], b[0]));
        
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });
        
        int[] result = new int[n];
        int resIdx = 0;
        int taskIdx = 0;
        long currentTime = 0;
        
        while (resIdx < n) {
            if (minHeap.isEmpty() && currentTime < sortedTasks[taskIdx][0]) {
                currentTime = sortedTasks[taskIdx][0];
            }
            
            while (taskIdx < n && sortedTasks[taskIdx][0] <= currentTime) {
                minHeap.offer(sortedTasks[taskIdx]);
                taskIdx++;
            }
            
            int[] currentTask = minHeap.poll();
            currentTime += currentTask[1];
            result[resIdx++] = currentTask[2];
        }
        
        return result;
    }
}
