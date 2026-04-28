public class Practise06042026{
    public static void removeDuplicate(int[] arr){
        int j=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[j]){
                j++;
                arr[j]=arr[i];
            }
        }
        for(int i=0;i<=j;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println(j);
    }
    public static void removeElement(int[] arr,int value){
        int i=0;
        int count=0;
        for(i=0;i<arr.length-count;i++){
            if(arr[i]==value){
                for(int k=i;k<arr.length-1;k++){
                    arr[k]=arr[k+1];
                    
                }
                count++;
                i--;
            }
        }
        for(int j=0;j<arr.length-count;j++){
            System.out.print(arr[j]+" ");
        }
    }
    public static int maxSubArray(int[] arr){
        int maxSum=arr[0];
        for(int i=0;i<arr.length;i++){
            int curSum=0;
            for(int j=i;j<arr.length;j++){
                curSum=curSum+arr[j];
                maxSum=Math.max(curSum, maxSum);
            }
        }
        return maxSum;
    }
    public static int KadanesMaxSub(int[] arr){
        int maxSum=arr[0];
        int curSum=0;

        for(int i=0;i<arr.length;i++){
            curSum=Math.max(curSum,0);
            curSum+=arr[i];
            maxSum=Math.max(curSum, maxSum);
        }
        return maxSum;
    }
    public static int[] kadanesIndexes(int[] arr){
        int globalMax=arr[0];
        int curMax=0;
        int L=0;
        int maxL=0,maxR=0;
        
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
    public static int circularSubArray(int[] arr){
        int globalMax=arr[0];
        int curMax=0;
        int globalMin=arr[0];
        int curMin=0;
        int total=0;

        for(int i:arr){
            curMax=Math.max(curMax+i,i);
            globalMax=Math.max(curMax,globalMax);

            curMin=Math.min(curMin+i,i);
            globalMin=Math.min(curMin,globalMin);
            total+=i;
        }
        if(globalMax<0){
            return globalMax;
        }
        return Math.max(globalMax, total-globalMin);
    }
    public static void main(String[] args) {
        int[] arr={5,-3,5,-3};
        //removeDuplicate(arr);
        //removeElement(arr,3);
        //System.out.println(KadanesMaxSub(arr));
        //int[] result=kadanesIndexes(arr);
        //System.out.println(result[0]+" "+result[1]);
        System.out.println(circularSubArray(arr));


    }
}