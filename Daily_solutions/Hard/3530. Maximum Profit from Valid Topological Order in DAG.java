class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            pre[edge[1]] |= 1 << edge[0];
        }

        int size = 1 << n;
        int[] dp = new int[size];

        for (int mask = 0; mask < size; mask++) {
            if (mask != 0 && dp[mask] == 0) continue;

            int pos = Integer.bitCount(mask) + 1;
            int remaining = (size - 1) ^ mask;

            while (remaining != 0) {
                int bit = remaining & -remaining;
                int i = Integer.numberOfTrailingZeros(bit);
                remaining ^= bit;

                if ((mask & pre[i]) == pre[i]) {
                    int next = mask | bit;

                    dp[next] = Math.max(
                        dp[next],
                        dp[mask] + score[i] * pos
                    );
                }
            }
        }

        return dp[size - 1];
    }
}
