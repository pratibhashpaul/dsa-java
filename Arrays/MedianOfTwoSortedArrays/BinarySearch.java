package Arrays.MedianOfTwoSortedArrays;

public class BinarySearch 
{

    public double findMedianSortedArrays(int[] nums1, int[] nums2) 
    {

        int m = nums1.length;
        int n = nums2.length;

        if (m > n) 
            {
                // Changing the array references
                int[] temp = nums1;
                nums1 = nums2;
                nums2 = temp;

                // Exchanging the values of m and n
                int t = m;
                m = n;
                n = t;
            }

        // Calculating the number of left-side elements
        int leftSize = (m + n + 1) / 2;

        int low = 0;
        int high = m;

        // Setting up the partitions
        while (low <= high)    
            {

                int i = low + (high - low) / 2;
                int j = leftSize - i;

                // Assigning values to the boundary variables
                int maxLeft1 = (i == 0)
                    ? Integer.MIN_VALUE
                    : nums1[i - 1];

                int minRight1 = (i == m)
                    ? Integer.MAX_VALUE
                    : nums1[i];

                int maxLeft2 = (j == 0)
                    ? Integer.MIN_VALUE
                    : nums2[j - 1];

                int minRight2 = (j == n)
                    ? Integer.MAX_VALUE
                    : nums2[j];

                // Checking whether the partitions are valid
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {

                if ((m + n) % 2 == 0) 
                    {
                    // Return the median for even-length arrays
                    return ((double) Math.max(maxLeft1, maxLeft2)
                            + Math.min(minRight1, minRight2)) / 2.0;
                } 
                else 
                {
                    // Return the median for odd-length arrays
                    return (double) Math.max(maxLeft1, maxLeft2);
                }

            } else if (maxLeft1 > minRight2) {

                // Move the partition in nums1 to the left
                high = i - 1;

            } else {

                // Move the partition in nums1 to the right
                low = i + 1;
            }
        }

        // Handles invalid input arrays
        throw new IllegalArgumentException("Invalid input arrays");
    }

    public static void main(String[] args) {

        BinarySearch obj = new BinarySearch();

        int[] nums1 = { 1, 3, 8, 9, 15 };
        int[] nums2 = { 7, 11, 18, 19, 21, 25 };

        double result = obj.findMedianSortedArrays(nums1, nums2);

        System.out.println("Median: " + result);
    }
}
