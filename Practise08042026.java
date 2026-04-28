
import java.util.Arrays;
import java.util.HashMap;

public class Practise08042026{
    public static boolean isStrongNumber(int n){
        int sum=0;
        int emer=n;
        while(n>0){
            int temp=n;
            temp=temp%10;
            sum+=factorial(temp);
            n=n/10;
        }
        if(sum==emer){
            return true;
        }else{
            return false;
        }
    }
    public static int hcf(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static int lcm(int a,int b){
        return (a*b)/hcf(a, b);

    }
    public static void primeNumber(){
        int count=0;
        int n=0;
        for( n=2;n<=100;n++){
            count=2;
            for(int i=2;i<n;i++){
                
                if(n%i==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(n);
            }

        }
    }
    public static void factors(int n){
        for(int i=1;i*i<n;i++){
            if(n%i==0){
                System.out.println(i);
                if(i != n/i){
            System.out.println(n/i);
        }
            }
        }
    }
    public static int secondSmallest(int[] arr){
        int n=Integer.MAX_VALUE;
        int emer=0;
        int i=0;
        for(i=0;i<arr.length;i++){
            if(arr[i]<n){
                n=arr[i];
                emer=i;
            }
        }
         n=Integer.MAX_VALUE;
        arr[emer]=Integer.MAX_VALUE;
        for(i=0;i<arr.length;i++){
            if(arr[i]<n){
                n=arr[i];
            }
        }
        return n;
    }
    public static void rotate(int[] arr){
        int last=arr.length-1;
        int lastElement=arr[last];

        for(int i=arr.length-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=lastElement;
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
    public static int binarySearch(int[] arr,int target){
        int left=0;
        int right=arr.length-1;

        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return -1;

    }
    public static int firstOccurence(int[] arr,int occurence){
        int left=0;
        int right=arr.length-1;
        int occuredAt=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]==occurence){
                right=mid-1;
                occuredAt=mid;
            }else if(arr[mid]>occurence){
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return occuredAt;
    }
    public static boolean findChar(String str,char ch){
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==ch){
                return true;
            }
        }
        return false;
    }
    
    public static int[] targetSum(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        Arrays.sort(arr);
        int sum=0;
        while(start<end){
            sum=arr[start]+arr[end];
            if(sum==target){
                return new int[]{start,end};
            }else if(sum>target){
                end--;
             }else{
                start++;
             }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
    //     boolean isStrong=findChar("akshay", 's');
    // System.out.println(isStrong);
    // //    int n=lcm(4,6);
    // //    int lcm=lcm(n, 8);
    // //    System.out.println(lcm);
    // //primeNumber();
    //  int[] arr={1,2,3,4,5,6};
    // // //  int n=firstOccurence(arr, 5);
    // // //  System.out.println(n);
    // // // rotate(arr);
    // int[] result = targetSum(arr, 4);
    // System.out.println(result[0]+" "+result[1]);
    // 
    // Integer[] arr = {5, 2, 9, 4, 7, 6};

    //     Arrays.sort(arr, (a, b) -> {
    //         if(a % 2 == 0 && b % 2 != 0) return -1; // even first
    //         if(a % 2 != 0 && b % 2 == 0) return 1;  // odd later
    //         return 0; // keep order otherwise
    //     });

    //     System.out.println(Arrays.toString(arr));
    // 
    // int[] arr = {5, 2, 9, 4, 7, 6};
    // int[] result=twoSum(arr, 6);
    // System.out.println(result[0]+" "+result[1]);
    // boolean is = palindrome();
    // System.out.println(is);
    int[] arr={1,2,0,1,2,0,1,2,0};
    dutch(arr);
    }

    public static int[] twoSum(int[] arr,int target){
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){
            int complement=target-arr[i];
            if(map.containsKey(complement)){
                return new int[]{ map.get(complement),i};
            }
            map.put(arr[i], i);
        }
        return new int[]{-1,-1};
    }
    public static void dutch(int[] arr){
        int start=0;
        int end=arr.length-1;
        int mid=0;

        while(mid<=end){
            if(arr[mid]==0){
                swap(arr, mid, start);
                mid++;
                start++;
            }else if(arr[mid]==1){
                mid++;
            }else{
                swap(arr, mid, end);
                end--;
            }
            
        }
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
    public static void swap(int[]arr,int i,int j){
        int temp=arr[i];
         arr[i]=arr[j];
        arr[j]=temp;
    }
    public static boolean palindrome(){
        String s="A man, a plan, a canal: Panama";
        int left=0;
        int right=s.length()-1;

        while(left<right){
            char l=s.charAt(left);
            char r=s.charAt(right);
            if(!Character.isLetterOrDigit(r)){
                right--;
            }
            else if(!Character.isLetterOrDigit(l)){
                left++;
            }else{
                if(Character.toLowerCase(l)!=Character.toLowerCase(r)){
                    return false;
                }
                left++;
                right--;
            }

        }
        return true;
    }
    public static void selctionSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            int maxIndex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[maxIndex]){
                    maxIndex=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[maxIndex];
            arr[maxIndex]=temp;
        }
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
    public static void sortBylength(){
        String[] arr={"apple","banana","carrot","kiwi"};
        for(String i:arr){
            System.out.print(i+" ");
        }
        Arrays.sort(arr, (a,b)->{
            if(a.length()==b.length()){
                return a.charAt(0)-b.charAt(0);
            }
            return a.length()-b.length();
        });
            
            
        System.out.println(""+Arrays.toString(arr));

    }
    public static void sortLast(){
        Integer[] arr={30, 12, 25, 47, 19, 20};
        Arrays.sort(arr,(a,b)->{
            int lastA=a%10;
            int lastB=b%10;
            if(lastA==lastB){
                return Integer.compare(a,b);
            }
            return Integer.compare(lastA,lastB);
        });
        for(int i:arr){
            System.out.println(i+" ");
        }
    }
    public static void sortEven(int [] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            if(arr[start]%2==0){
                start++;
            }else if(arr[end]%2!=0){
                end--;
            }else{
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
        }
        for (int i : arr) {
            System.out.print(i+" ");
            
        }
    }
    public static int factorial(int n){
        int a=1;
        for(int i=1;i<=n;i++){
            a*=i;
        }
        return a;
    }
}