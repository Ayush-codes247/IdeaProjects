import java.util.*;

public class VillageProsperity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = scanner.nextInt(); // Number of villages
            long maxInvestment = scanner.nextLong(); // Maximum investment
            int prosperityThreshold = scanner.nextInt(); // Threshold for thriving
            int thrivingBonus = scanner.nextInt(); // Bonus for thriving villages
            int developingBonus = scanner.nextInt(); // Bonus for non-thriving villages

            int[] prosperity = new int[n];
            for (int i = 0; i < n; i++) {
                prosperity[i] = scanner.nextInt();
            }

            // Separate thriving and non-thriving villages
            List<Integer> nonThriving = new ArrayList<>();
            int thrivingCount = 0;
            for (int p : prosperity) {
                if (p >= prosperityThreshold) {
                    thrivingCount++;
                } else {
                    nonThriving.add(p);
                }
            }

            // Sort non-thriving villages to prioritize the weakest
            Collections.sort(nonThriving);

            // Use a priority queue to manage investments
            PriorityQueue<Integer> pq = new PriorityQueue<>();
            for (int p : nonThriving) {
                pq.add(p);
            }

            // Invest resources to maximize thriving villages
            while (!pq.isEmpty() && maxInvestment > 0) {
                int p = pq.poll();
                long required = prosperityThreshold - p;
                if (required <= maxInvestment) {
                    maxInvestment -= required;
                    thrivingCount++;
                } else {
                    break;
                }
            }

            // Calculate the minimum prosperity of non-thriving villages
            int minNonThriving = Integer.MAX_VALUE;
            if (!pq.isEmpty()) {
                minNonThriving = pq.peek();
            } else if (thrivingCount == n) {
                minNonThriving = 0;
            }

            // Calculate the prosperity score
            long score = (long) thrivingCount * thrivingBonus;
            if (minNonThriving != Integer.MAX_VALUE) {
                score += (long) minNonThriving * developingBonus;
            }

            System.out.println(score);
        }
    }
}
