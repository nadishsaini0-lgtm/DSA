import java.util.*;
public class sol {
    
    public  static int[] getConcatenation(int[] nums) {
        int n = nums.length;
        if (n<1 && n>1000){
            return new int[0];
        }
        int[] ans = new int[2 * n];
        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }
        return ans;
    }
public static void main(String args[]){
    
   int num[]={1,2,3,4,};
   int ans[]=new int[2*num.length];
   
   ans=getConcatenation(num);
   System.out.println(Arrays.toString(ans));


}
    
}
