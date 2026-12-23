class Solution {
    public int coinChange(int[] coins, int amount) {
        
        Deque<int[]> q = new ArrayDeque<>();
        boolean[] visited = new boolean[amount + 1];
        q.offer(new int[] {0, 0});
        visited[0] = true;

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            if(cur[0] == amount) return cur[1];

            for(int i = 0; i < coins.length; i ++) {
                long nextAmount = (long)cur[0] + (long)coins[i];
                
                int nextCnt = cur[1] + 1;
                
                if(nextAmount > amount) continue;

                if(visited[(int)nextAmount]) continue;
                
                visited[(int)nextAmount] = true;
                q.offer(new int[] {(int)nextAmount, nextCnt});
            }

        }

        return -1;
    }
}
