class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] p = new long[nums.length];
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            p[i] = sum;
        }
        
        int i = 0;
        int j = nums.length - 1;
        long min = Long.MAX_VALUE;
        int in = 0;
    
        while (i <= j) {
            long leftAvg = p[i] / (i + 1);
            long rightAvg = (i == j) ? 0 : (p[j] - p[i]) / (j - i);
            
            long m = Math.abs(leftAvg - rightAvg);
            
            if (m < min) {
                min = m;
                in = i;
            }
            else if (m == min) {
                if (in > i)
                    in = i;
            }
            i++;
        }
        return in;
    }
}
