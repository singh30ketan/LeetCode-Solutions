class Solution {
    public int firstMatchingIndex(String s) {
        int ans=-1;
        int i=0;
        int j=s.length()-1;

        while(i<=j){
            if(s.charAt(i)==s.charAt(j)){
                ans=i;
                return ans;
            }
            i++;
            j--;
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna