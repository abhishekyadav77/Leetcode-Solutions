class Solution {
    public int minimumBuckets(String hamsters) {
        int buckets = 0;
        int n = hamsters.length();
        
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Try placing a bucket to the right first
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Skip i + 1 (the bucket) and i + 2 (potentially another fed hamster)
                    i += 2; 
                } 
                // 2. Otherwise, check if a bucket can be placed to the left
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Trapped hamster with no adjacent empty spaces
                else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}