public class NthRoot {
    public static int function(int mid,int n,int m){
        long ans=1;
        for(int i=1;i<=n;i++){
            ans=ans*mid;
            if(ans>m){
                return 2;
            }
        }
        if(ans==m){
            return 1;
        }
        return 0;
    }
    public static int root(int n,int m){
        int low=1,high=m;
        while(low<=high){
            int mid=(low+high)/2;
            int midN=function(mid,n,m);
            if(midN==1){
                return mid;
            }
            else if(midN==0){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int n=4,m=69;
        int ans=root(n,m);
        System.out.println(ans);
    }
}
