
import java.util.HashMap;
import java.util.HashSet;

public class Practise10042026{
    public static int longTurbulent(int[] arr){
        int res=0;
        int up=1;
        int down=1;

        for(int i=1;i<arr.length;i++){
            if(arr[i-1]>arr[i]){
                up=down+1;
                down=1;
            }else if(arr[i-1]<arr[i]){
                down=up+1;
                up=1;
            }else{
                up=1;
                down=1;
            }
            res=Math.max(res,Math.max(up,down));
        }
        return res;
    }
    public static boolean twoEleInWindow(int[] nums,int k){
        int L=0;

        HashSet<Integer> window=new  HashSet<>();


        for(int R=0;R<nums.length;R++){
            if((R-L+1)>k){
                window.remove(nums[L]);
                L++;
            }
            if(window.contains(nums[R])){
                return true;
            }
            window.add(nums[R]);
            
        }
        return false;
    }
    public static int numOfSubarrays(int[] arr, int k, int threshold) {
        int L=0;
        double result =0;
        int count=0;
        double avg=0;
        for(int i=0;i<k;i++){
            result+=arr[i];
        }
        if((result/k)>=threshold) count++;
        
        for(int R=k;R<arr.length;R++){
            if((R-L+1)>k){
                result-=arr[L];
                L++;
            }
            result+=arr[R];
             if((result/k)>=threshold){
                count++;
            }
            
            
        }
        return count;
    }
    public static boolean duplicateWithInSize(int[] arr,int k){
        int L=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int R=0;R<arr.length;R++){
            
            if(map.containsKey(arr[R])){
                int previousIndex=map.get(arr[R]);

                if(R-previousIndex<=k){
                    return true;
                }
            }
            map.put(R, arr[R]);
        }
        return false;
    }
    public static int lengthOfLongSubArray(int[] arr){
        int count=1;
        int max=1;
        for(int R=1;R<arr.length;R++){
            if(arr[R-1]==arr[R]){
                count++;
            }else{
                count=1;
            }
            max=Math.max(max,count);
        }
        return max;
    }
    public static int minLengthTarget(int[] arr,int target){
        int L=0;
        int result=0;
        int ans=Integer.MAX_VALUE;
        for(int R=0;R<arr.length;R++){
            result+=arr[R];
            while(result>=target){
                ans=Math.min(ans,(R-L+1));
                result-=arr[L];
                L++;         
            }
            
            
            
        }
        return  ans==Integer.MAX_VALUE?0:ans;
    }
    public static int lengthOfLongestSubstring(String s) {
        int L=0;
        HashSet<Character> set=new HashSet<>();
        int ans=Integer.MIN_VALUE;
        for(int R=0;R<s.length();R++){
            while(set.contains(s.charAt(R))){
                set.remove(s.charAt(L));
                L++;
            }
            set.add(s.charAt(R));
            ans=Math.max(ans,set.size());
            
        }
        return ans==Integer.MIN_VALUE?0:ans;
    }
    public static int characterReplacement(String s, int k) {
        int L=0;
        int result=0;
        int maxFreq=0;
        int[] count=new int[26];

        for(int R=0;R<s.length();R++){

            count[s.charAt(R)-'A']++;
            maxFreq=Math.max(maxFreq, count[s.charAt(R)-'A']);

            while((R-L+1)-maxFreq>k){
                count[s.charAt(L)-'A']--;
                L++;
            }
            result=Math.max(result,(R-L+1));
        }
        return result;
    }
    public static void main(String[] args){
        // int[] arr={2,3,1,2,4,3};
       
        // int n= minLengthTarget(arr, 6);
        // System.out.println(n);
        String s="AABBABB";
        int n=characterReplacement(s, 2);
        System.out.println(n);
    }
}