//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.util.*;
//
//public class ag8 {
//    public static class WizardRanges {
//
//        static class Range {
//            int start, end, index;
//
//            Range(int start, int end, int index) {
//                this.start = start;
//                this.end = end;
//                this.index = index;
//            }
//        }
//
//        // Fenwick Tree (Binary Indexed Tree) class
//        static class FenwickTree {
//            int[] tree;
//
//            FenwickTree(int n) {
//                tree = new int[n + 1];
//            }
//
//            void update(int index, int delta) {
//                while (index < tree.length) {
//                    tree[index] += delta;
//                    index += index & -index;
//                }
//            }
//
//            int query(int index) {
//                int sum = 0;
//                while (index > 0) {
//                    sum += tree[index];
//                    index -= index & -index;
//                }
//                return sum;
//            }
//        }
//    }
//
//
//        public static void main(String[] args) throws IOException {
//            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//            StringBuilder result = new StringBuilder();
//
//            int n = Integer.parseInt(br.readLine());
//            Range[] ranges = new Range[n];
//            Set<Integer> allEnds = new HashSet<>();
//
//            // Reading the ranges and collecting all end points for coordinate compression
//            for (int i = 0; i < n; i++) {
//                String[] input = br.readLine().split(" ");
//                int x = Integer.parseInt(input[0]);
//                int y = Integer.parseInt(input[1]);
//                ranges[i] = new Range(x, y, i);
//                allEnds.add(y);
//            }
//
//            // Coordinate compression: map the end points to a smaller range
//            List<Integer> sortedEnds = new ArrayList<>(allEnds);
//            Collections.sort(sortedEnds);
//            Map<Integer, Integer> endToCompressed = new HashMap<>();
//
//            for (int i = 0; i < sortedEnds.size(); i++) {
//                endToCompressed.put(sortedEnds.get(i), i + 1); // 1-based index
//            }
//
//            // Step 1: Sorting ranges for "Containment of Power" (sort by start ascending, end descending)
//            Arrays.sort(ranges, (a, b) -> a.start != b.start ? Integer.compare(a.start, b.start) : Integer.compare(b.end, a.end));
//
//            // Step 2: Counting "Containment of Power"
//            FenwickTree fenwick = new FenwickTree(sortedEnds.size());
//            int[] contains = new int[n];
//
//            for (int i = 0; i < n; i++) {
//                Range current = ranges[i];
//                int compressedEnd = endToCompressed.get(current.end);
//                contains[current.index] = fenwick.query(compressedEnd);
//                fenwick.update(compressedEnd, 1);
//            }
//
//            // Step 3: Sorting ranges for "Contained by Others" (sort by start descending, end ascending)
//            Arrays.sort(ranges, (a, b) -> a.start != b.start ? Integer.compare(b.start, a.start) : Integer.compare(a.end, b.end));
//
//            // Step 4: Counting "Contained by Others"
//            Arrays.fill(fenwick.tree, 0);
//            int[] contained = new int[n];
//
//            for (int i = 0; i < n; i++) {
//                Range current = ranges[i];
//                int compressedEnd = endToCompressed.get(current.end);
//                contained[current.index] = fenwick.query(compressedEnd);
//                fenwick.update(compressedEnd, 1);
//            }
//
//            // Step 5: Output the result
//            for (int i = 0; i < n; i++) {
//                result.append(contains[i]).append(" ");
//            }
//            result.append("\n");
//
//            for (int i = 0; i < n; i++) {
//                result.append(contained[i]).append(" ");
//            }
//            result.append("\n");
//
//            System.out.print(result);
//        }
//    }
//}
