class Solution {
    public static long helper2(long a , long b , long c , long d)
    {
        return (long)Math.max(d , Math.max(c,Math.max(b,a)));
    }
    public static long helper(int []nums)
    {
        Arrays.sort(nums);//sorting the array
        long positive_bound = 100000L;
        long negative_bound = -100000L;
        long product1 = (long)(negative_bound * nums[1] * nums[nums.length - 1]);
        long product2 = (long)(positive_bound * nums[0] * nums[1]);
        long product3 = (long)(positive_bound *  nums[nums.length - 1] * nums[nums.length - 2]);
        long product4 = (long)(negative_bound*(long)nums[0] * nums[nums.length - 1]);
        return helper2(product1,product2,product3,product4);
    }

    public long maxProduct(int[] nums) {
        return helper(nums);
    }
}