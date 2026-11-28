// Question: 278. First Bad Version

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;

        while(low < high)
        {
            int mid = low + (high - low) / 2;  // Avoid overflow

            if(isBadVersion(mid))
            {
                high = mid; // mid could be the first bad -> keep it, search left
            }
            else 
            {
                low = mid + 1;  // mid is good -> first bad is strictly right
            }
        }
        return low; // low == high == first bad version
    }
}