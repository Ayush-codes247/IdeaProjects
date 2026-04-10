public class Solution {
    public static void main(String[] args) {
        int cost1 = 50, cost2 = 55, costBoth = 72, need1 = 5, need2 = 3;

        System.out.println(minimumCost(cost1, cost2, costBoth, need1, need2));
    }
    public static long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long minCost =  0;

        for(int both = 0; both <= Math.max(need1, need2); both++){
            long total = (long) both * costBoth;

            int rem1 = Math.max(0, need1 - both);
            int rem2 = Math.max(0, need2 - both);

            total += rem1 * cost1;
            total += rem2 * cost1;

            minCost = Math.min(minCost, total);
        }
        return minCost;
    }
}
