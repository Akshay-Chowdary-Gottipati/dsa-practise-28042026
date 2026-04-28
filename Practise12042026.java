
import java.util.Arrays;

public class Practise12042026{
    public static int pivot(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            int mid=start+(end-start)/2;
            if(mid<end&&arr[mid]>arr[mid+1]){
                return mid;
            }
            if(mid>start&&arr[mid]<arr[mid-1]){
                return mid-1;
            }
            if(arr[start]<=arr[mid]){
                start=mid;
            }else{
                end=mid-1;
            }
        }
        return -1;
    }
    public static int binarySearch(int[] arr,int target,int start,int end){
        while(start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                    end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return -1;
    }
    public static int search(int[] nums,int target){
        int pivot = pivot(nums);

        if(nums[pivot]==-1){
            return binarySearch(nums, target, 0, nums.length-1);
        }
        if(target>nums[0]){
            return binarySearch(nums, target, 0, pivot-1);
        }else if(target<nums[0]){
            return binarySearch(nums, target, pivot+1,nums.length-1);
        }else{
            return -1;
        }
        
    }
    public static int rotationCountInRotatedSortedArray(int[] arr){
        int start=0;
        int end=arr.length-1;
        int emer=0;
        int count=0;
        while(arr[start]>arr[end]){
            emer=arr[start];
            for(int i=0;i<arr.length-1;i++){
                arr[i]=arr[i+1];
            }
            arr[arr.length-1]=emer;
            count++;
        }
        return count;
    }
    public static int rotationCountInRotatedSortedArray2(int[] arr){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(mid<end&&arr[mid]>arr[mid+1]){
                return mid+1;
            }
            if(mid>start&&arr[mid]<arr[mid-1]){
                return mid;
            }
            if(arr[start]>=mid){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return -1;
    }
    public static int pivotWithDuplicates(int[] arr){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(mid<end&&arr[mid]>arr[mid+1]){
                return mid+1;
            }
            if(mid>start&&arr[mid]<arr[mid-1]){
                return mid;
            }
            if(arr[start]==arr[mid]&&arr[mid]==arr[end]){

                
                if(arr[start]>arr[start+1]){
                    return start;
                }
                start++;
                if(arr[end]<arr[end-1]){
                    return end-1;
                }
                end--;
            }
            if(arr[start]<arr[mid]||(arr[start]==arr[mid]&&arr[mid]<arr[end])){
                start=mid+1;
            }else{
                end=mid-1;
            }

        }
        return -1;
    }
    public static int splitArrayLargestSum(int[] arr,int m){
        int start=0;
        int end=0;
        for(int i:arr){
            start=Math.max(start,i);
            end+=i;
        }
        
        while(start<end){
            int mid=start+(end-start)/2;

            int pieces=1;
            int sum=0;
            for(int i:arr){
                if(sum+i>mid){
                    sum=i;
                    pieces++;
                }else{
                    sum+=i;
                }
            }
            if(pieces>m){
                start=mid+1;
            }else{
                end=mid;
            }

        }
        return end;
    }
    public static int[] binaryForTwoD(int[][] arr ,int target){
        int r=0;
        int c=arr.length-1;

        while(r<arr.length&&c>=0){
            if(arr[r][c]==target){
                return new int[]{r,c};
            }
            if(arr[r][c]>target){
                c--;
            }else{
                r++;
            }
        }
        return new int[]{-1,-1};
    }
    public static int[] twoDarray(){
        int[][] arr={{1,2,3},
                    {4,5,6},
                    {7,8,9}
                    };
        
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i][j]==4){
                    return new int[] {i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int[][] arr={{1,2,3},
                    {4,5,6},
                    {7,8,9}
                    };
        
        System.out.println(Arrays.toString(binaryForTwoD(arr, 8)));
        
    }
}