public class SqrtofNumber {
    public static int square_root(int n){
        int low=1,high=n;
        while(low<=high){
            int mid=(low+high)/2;
            if((mid*mid)<=n){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
    public static void main(String[] args) {
        int n=28;
        int ans=square_root(n);
        System.out.println(ans);
    }
}
