public class Practise07042026{
    public static int maxProduct(int[] nums) {
        int maxSum = nums[0];
        int curr = 0;

        for(int i=0;i<nums.length;i++){
            curr=1;
            for(int j=i;j<nums.length;j++){
                curr*=nums[j];
                maxSum=Math.max(curr, maxSum);
            }
        }
        return maxSum;
     }
     public static int maxSub(int[] arr){
        int curSum=0;
        int maxSum=arr[0];
        for(int i=0;i<arr.length;i++){
            curSum=Math.max(arr[i], curSum+arr[i]);
            maxSum=Math.max(curSum,maxSum);
        }

        return maxSum;
     }
     
     public static void removeDuplicate(int[] arr){
        int i=0;
        for(int j=1;j<arr.length;j++){
            if(arr[j]!=arr[i]){
                i++;
                arr[i]=arr[j];
            }
        }
        for(int k=0;k<=i;k++){
            System.out.print(arr[k]+" ");
        }

     }
     public static int circularMaxSub(int[] arr){
        int globalMax=arr[0];
        int globalMin=arr[0];
        int curMax=0;
        int curMin=0;
        int total=0;

        for(int i=0;i<arr.length;i++){
            curMax=Math.max(arr[i],curMax+arr[i]);
            globalMax=Math.max(curMax,globalMax);

            curMin=Math.min(arr[i],curMin+arr[i]);
            globalMin=Math.min(curMin,globalMin);

            total+=arr[i];
        }
        if(globalMax<0) return globalMax;

        return Math.max(globalMax,total-globalMin);
     }
     public static int[] maxIndexes(int[] arr){
        int globalMax=arr[0];
        int curMax=0;
        int L=0,maxL=0,maxR=0;

        for(int R=0;R<arr.length;R++){
            if(curMax<0){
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
     public static int maxSubArray(int[] arr){
        int curSum=0;
        int maxSum=arr[0];
        for(int i=0;i<arr.length;i++){
            curSum=Math.max(arr[i], curSum+arr[i]);
            maxSum=Math.max(curSum,maxSum);
        }

        return maxSum;
     }
     public static int maxProduct2(int[] arr){
        int result=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            result=Math.max(result, arr[i]);
        }

        int maxProd=1;
        int minProd=1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                minProd=1;
                maxProd=1;
                continue;
            }
            int temp=arr[i]*maxProd;
            maxProd=Math.max(minProd*arr[i],maxProd*arr[i]);
            maxProd=Math.max(arr[i],maxProd);

            minProd=Math.min(temp,minProd*arr[i]);
            minProd=Math.min(arr[i],minProd);
            result=Math.max(result, maxProd);
            
        }
        return result;

     }
    public static void main(String[] args) {
        int[] arr ={-2,3,-4};
        //System.out.println(maxProduct(arr));
        //removeDuplicate(arr);
       //System.out.println(circularMaxSub(arr));
       //int[]  resul=maxIndexes(arr);
       //System.out.println(resul[0]+" "+resul[1]);
       //removeDuplicate(arr);
        System.out.println(maxProduct2(arr));
    }
    public static int missingValues(int[] arr){
        int result=0;
        for(int j=1;j<arr.length;j++){
            if(arr[j]-arr[j-1]!=1){
                result=arr[j-1]+1;
            }
        }
        return result;
    }
    
}