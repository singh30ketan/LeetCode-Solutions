class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // int answer=0;
        // int i=1;
        // while(true){
        //     if(i%a==0 || i%b==0 || i%c==0){
        //         n--;
        //     }
        //     if(n==0){
        //         answer=i;
        //         break;
        //     }
        //     i++;
        // }
        // return answer;
        //brute force method will not work as the input range is e9. 
        

        //first step
        long answer=0;
        long A=a, B=b, C=c;
        long ab=lcm(A,B), bc=lcm(B,C), ca=lcm(C,A), abc=lcm(ab,C);
        long l=1;
        long r=2000000000;
        while(l<=r){
            long mid=l+(r-l)/2;
            long count=mid/A + mid/B + mid/C - mid/ab - mid/bc -mid/ca + mid/abc;
            if(count>=n){
                answer=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return (int)answer;
    }

    public long lcm(long a, long b){
        return a/gcd(a,b) * b;
    }

    public long gcd(long a, long b){
        return b==0 ? a:gcd(b,a%b);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna