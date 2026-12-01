class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
         long low = 1;
        long high = 2_000_000_000L; // Problem constraint guarantees result <= 2 * 10^9
        
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);
        
        while (low < high) {
            long mid = low + (high - low) / 2;
            
            // Inclusion-Exclusion Principle to count numbers <= mid divisible by a, b, or c
            long count = (mid / a) + (mid / b) + (mid / c) 
                       - (mid / ab) - (mid / ac) - (mid / bc) 
                       + (mid / abc);
            
            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        
        return (int) low;
    }
    
    // Greatest Common Divisor using Euclidean algorithm
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
    
    // Least Common Multiple (divide before multiply to prevent overflow)
    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}