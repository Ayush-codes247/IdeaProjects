package Module6;

import java.util.Random;

/**
 * The StdRandom class provides static methods for generating
 * pseudorandom numbers from various discrete and continuous distributions.
 *
 * This is a simplified version of Princeton's StdRandom library.
 * The original is available at: https://algs4.cs.princeton.edu/code/
 */
public class StdRandom {

    private static Random random = new Random();

    // Private constructor to prevent instantiation
    private StdRandom() {
    }

    /**
     * Sets the seed of the pseudorandom number generator.
     *
     * @param seed the seed
     */
    public static void setSeed(long seed) {
        random.setSeed(seed);
    }

    /**
     * Returns a random real number uniformly in [0, 1).
     *
     * @return a random real number uniformly in [0, 1)
     */
    public static double uniform() {
        return random.nextDouble();
    }

    /**
     * Returns a random integer uniformly in [0, n).
     *
     * @param n number of possible integers
     * @return a random integer uniformly between 0 (inclusive) and n (exclusive)
     * @throws IllegalArgumentException if n <= 0
     */
    public static int uniform(int n) {
        if (n <= 0) throw new IllegalArgumentException("argument must be positive");
        return random.nextInt(n);
    }

    /**
     * Returns a random long uniformly in [0, n).
     *
     * @param n number of possible longs
     * @return a random long uniformly between 0 (inclusive) and n (exclusive)
     * @throws IllegalArgumentException if n <= 0
     */
    public static long uniform(long n) {
        if (n <= 0L) throw new IllegalArgumentException("argument must be positive");

        // Rejection sampling to ensure uniform distribution
        long bits, val;
        do {
            bits = (random.nextLong() >>> 1);
            val = bits % n;
        } while (bits - val + (n - 1) < 0L);

        return val;
    }

    /**
     * Returns a random real number uniformly in [a, b).
     *
     * @param a the left endpoint
     * @param b the right endpoint
     * @return a random real number uniformly in [a, b)
     * @throws IllegalArgumentException if b <= a or if a or b is infinite or NaN
     */
    public static double uniform(double a, double b) {
        if (!(a < b)) throw new IllegalArgumentException("invalid range");
        return a + uniform() * (b - a);
    }

    /**
     * Returns a random integer uniformly in [a, b].
     *
     * @param a the left endpoint
     * @param b the right endpoint
     * @return a random integer uniformly in [a, b]
     * @throws IllegalArgumentException if b < a
     */
    public static int uniform(int a, int b) {
        if (b < a) throw new IllegalArgumentException("invalid range");
        if (b == a) return a;
        return a + uniform(b - a + 1);
    }

    /**
     * Returns a random boolean from a Bernoulli distribution with success
     * probability p.
     *
     * @param p the probability of returning true
     * @return true with probability p and false with probability 1-p
     * @throws IllegalArgumentException if p is not between 0.0 and 1.0
     */
    public static boolean bernoulli(double p) {
        if (!(p >= 0.0 && p <= 1.0))
            throw new IllegalArgumentException("probability must be between 0 and 1");
        return uniform() < p;
    }

    /**
     * Returns a random boolean from a Bernoulli distribution with success
     * probability 1/2.
     *
     * @return true with probability 1/2 and false with probability 1/2
     */
    public static boolean bernoulli() {
        return bernoulli(0.5);
    }

    /**
     * Returns a random real number from a standard Gaussian distribution.
     *
     * @return a random real number from a standard Gaussian distribution
     * (mean 0 and standard deviation 1)
     */
    public static double gaussian() {
        return random.nextGaussian();
    }

    /**
     * Returns a random real number from a Gaussian distribution with mean μ
     * and standard deviation σ.
     *
     * @param mu    the mean
     * @param sigma the standard deviation
     * @return a random real number from a Gaussian distribution with mean mu
     * and standard deviation sigma
     */
    public static double gaussian(double mu, double sigma) {
        return mu + sigma * gaussian();
    }

    /**
     * Returns a random integer from a geometric distribution with success
     * probability p.
     *
     * @param p the parameter of the geometric distribution
     * @return a random integer from a geometric distribution with success
     * probability p; or Integer.MAX_VALUE if p is (nearly) equal to 1.0
     * @throws IllegalArgumentException if p is not between 0 and 1
     */
    public static int geometric(double p) {
        if (!(p >= 0.0 && p <= 1.0))
            throw new IllegalArgumentException("probability must be between 0 and 1");
        return (int) Math.ceil(Math.log(uniform()) / Math.log(1.0 - p));
    }

    /**
     * Returns a random integer from a Poisson distribution with rate λ.
     *
     * @param lambda the rate of the Poisson distribution
     * @return a random integer from a Poisson distribution with rate lambda
     * @throws IllegalArgumentException if lambda <= 0.0 or is infinite or NaN
     */
    public static int poisson(double lambda) {
        if (!(lambda > 0.0))
            throw new IllegalArgumentException("lambda must be positive");
        if (Double.isInfinite(lambda))
            throw new IllegalArgumentException("lambda must not be infinite");

        // Using Knuth's algorithm
        int k = 0;
        double p = 1.0;
        double expLambda = Math.exp(-lambda);

        do {
            k++;
            p *= uniform();
        } while (p > expLambda);

        return k - 1;
    }

    /**
     * Returns a random real number from the standard Pareto distribution.
     *
     * @return a random real number from the standard Pareto distribution
     */
    public static double pareto() {
        return pareto(1.0);
    }

    /**
     * Returns a random real number from a Pareto distribution with
     * shape parameter α.
     *
     * @param alpha shape parameter
     * @return a random real number from a Pareto distribution with shape
     * parameter alpha
     * @throws IllegalArgumentException if alpha <= 0.0
     */
    public static double pareto(double alpha) {
        if (!(alpha > 0.0))
            throw new IllegalArgumentException("alpha must be positive");
        return Math.pow(1 - uniform(), -1.0 / alpha) - 1.0;
    }

    /**
     * Rearranges the elements of the specified array in uniformly random order.
     *
     * @param a the array to shuffle
     */
    public static void shuffle(Object[] a) {
        validateNotNull(a);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int r = i + uniform(n - i);     // between 'i' and n-1
            Object temp = a[i];
            a[i] = a[r];
            a[r] = temp;
        }
    }

    /**
     * Rearranges the elements of the specified array in uniformly random order.
     *
     * @param a the array to shuffle
     */
    public static void shuffle(double[] a) {
        validateNotNull(a);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int r = i + uniform(n - i);     // between i and n-1
            double temp = a[i];
            a[i] = a[r];
            a[r] = temp;
        }
    }

    /**
     * Rearranges the elements of the specified array in uniformly random order.
     *
     * @param a the array to shuffle
     */
    public static void shuffle(int[] a) {
        validateNotNull(a);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int r = i + uniform(n - i);     // between i and n-1
            int temp = a[i];
            a[i] = a[r];
            a[r] = temp;
        }
    }

    /**
     * Rearranges the elements of the specified subarray in uniformly random order.
     *
     * @param a  the array to shuffle
     * @param lo the left endpoint (inclusive)
     * @param hi the right endpoint (exclusive)
     */
    public static void shuffle(Object[] a, int lo, int hi) {
        validateNotNull(a);
        validateSubarrayIndices(lo, hi, a.length);

        for (int i = lo; i < hi; i++) {
            int r = i + uniform(hi - i);     // between i and hi-1
            Object temp = a[i];
            a[i] = a[r];
            a[r] = temp;
        }
    }

    /**
     * Returns a uniformly random permutation of n elements.
     *
     * @param n number of elements
     * @return an array of length n that is a uniformly random permutation
     * of 0, 1, ..., n-1
     * @throws IllegalArgumentException if n < 0
     */
    public static int[] permutation(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        int[] perm = new int[n];
        for (int i = 0; i < n; i++)
            perm[i] = i;
        shuffle(perm);
        return perm;
    }

    /**
     * Returns a uniformly random permutation of k elements from n elements.
     *
     * @param n number of elements
     * @param k number of elements to select
     * @return an array of length k that is a uniformly random permutation
     * of k elements from {0, 1, ..., n-1}
     * @throws IllegalArgumentException if n < 0 or k < 0 or k > n
     */
    public static int[] permutation(int n, int k) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (k < 0 || k > n) throw new IllegalArgumentException("k must be between 0 and n");

        int[] perm = new int[k];
        for (int i = 0; i < k; i++) {
            int r = uniform(i + 1);    // between 0 and i
            perm[i] = perm[r];
            perm[r] = i;
        }
        for (int i = k; i < n; i++) {
            int r = uniform(i + 1);    // between 0 and i
            if (r < k) perm[r] = i;
        }
        return perm;
    }

    // Helper methods for validation
    private static void validateNotNull(Object x) {
        if (x == null)
            throw new IllegalArgumentException("argument is null");
    }

    private static void validateSubarrayIndices(int lo, int hi, int length) {
        if (lo < 0 || hi > length)
            throw new IllegalArgumentException("subarray indices out of bounds");
        if (lo > hi)
            throw new IllegalArgumentException("invalid subarray range");
    }
}
