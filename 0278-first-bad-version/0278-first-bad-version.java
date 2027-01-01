/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
         int start=0,end=n;
        while (start<end) { 
            int mid=start+(end-start)/2;
            boolean ans= isBadVersion(mid);
            // if (ans == true && isBadVersion(mid-1)== false ) {
            //   return mid;
            // } 
            if(ans==true) {
                 end=mid;
            }
            else{
                start=mid+1;
            }
            }
            return end;
    }
}