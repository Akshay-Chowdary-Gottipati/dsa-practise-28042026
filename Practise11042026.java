
import java.util.HashMap;
import java.util.HashSet;

public class Practise11042026{
    public static int[] maxIndexes(int[] arr){
        int L=0;
        int maxL=0;
        int maxR=0;
        int globalMax=arr[0];
        int curMax=arr[0];

        for(int R=0;R<arr.length;R++){
            if(curMax<0){
                curMax=0;
                L=R;
            }
            curMax+=arr[R];
            if(curMax>globalMax){
                globalMax=curMax;
                maxL=L;
                maxR=R;
            }
        }
        return new int[]{maxL,maxR};
    }
    public static int peakINdex(int[] arr){
        int L=0;
        int R=arr.length-1;

        while(L<R){
            int mid=L+(R-L)/2;
            if(arr[mid]>arr[mid+1]){
                R=mid;
            }else{
                L=mid+1;
            }
        }
        return R;
        
    }
    public static int removeElement(int[] arr,int k){
        int L=0;
        for(int R=0;R<arr.length;R++){
            if(arr[R]!=k){
                arr[L]=arr[R];
                L++;
            }
        }
        return L;
    }
    public static int maxTurbulentArray(int[] arr){
        int up=1,down=1;
        int maxTur=1;

        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[i-1]){
                up=down+1;
                down=1;
            }else if(arr[i]<arr[i-1]){
                down=up+1;
                up=1;
            }else{
                down=1;
                up=1;
            }
            maxTur=Math.max(maxTur,Math.max(up,down));
        }
        return maxTur;
    }
    public static boolean duplicate(int[] arr,int k) {
        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                return  true;
            }
            set.add(arr[i]);
            if(set.size()>k){
                set.remove(arr[i-k]);
            }
        }
        return false;

    }
    public static boolean duplicateUsingHashMap(int[] arr,int k){
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                int previousIndex=map.get(arr[i]);

                if((i-previousIndex)<=k){
                    return true;
                }
                map.put(arr[i],i);
            }
        }
        return false;
    }
    public static int numOfSubarrays(int[] arr, int k, int threshold){
        int result=0;
        int L=0;
        int count=0;
        
         for(int i=0;i<k;i++){
             result+=arr[i];
         }
         if((result)/k>=threshold) count++;
        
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
    public static int minSubArraySum(int[] arr,int target){
        int L=0;
        int result =0;
        int minLength=Integer.MAX_VALUE;

        for(int R=0;R<arr.length;R++){
            result+=arr[R];
            while(result>=target){
                minLength=Math.min(minLength,(R-L+1));
                result-=arr[L];
                L++;
            }
        }
        return minLength;
    }
    public static int longestSubWithoutRepeatingItsArray(String s){
        int L=0;
        int maxLength=Integer.MIN_VALUE;
        HashSet<Character> set = new HashSet<>();

        for(int R=0;R<s.length();R++){
            while(set.contains(s.charAt(R))){
                set.remove(s.charAt(L));
                L++;
            }
            maxLength=Math.max(maxLength,(R-L+1));
            set.add(s.charAt(R));
        }
        return maxLength;
    }
    public static int longestCharReplacement(String s,int k){
        int L=0;
        int maxFreq=Integer.MIN_VALUE;
        int[] count=new int[26];
        int result=0;

        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'A']++;
            maxFreq=Math.max(maxFreq,count[s.charAt(i)-'A']);

            while((i-L+1)-maxFreq>k){
                count[s.charAt(L)-'A']--;
                L++;
            }
            result=Math.max(maxFreq,(i-L+1));

        }
        return result;
    }
    public static int 
    public static void main(String[] args){
        int[] arr={1,4,4};
        // int[] result=maxIndexes(arr);
        // System.out.println(result[0]+" "+result[1]);
        String n="ABAB";
        int m=longestCharReplacement(n, 2);
        System.out.println(m);
    }
}