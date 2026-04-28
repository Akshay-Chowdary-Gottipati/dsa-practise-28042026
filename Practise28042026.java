public class Practise28042026{
    public static void print(int i, int n){
        if(i>n){
            return;
        }
        System.out.println("akshay");
        print(i+1,n);
        
    }
    public static void printLinearly(int i,int n){
        if(i>n){
            return;
        }
        System.out.println(i);
        printLinearly(i+1, n);
    }
    public static void printNtoOne(int n){
        if(n<0){
            return;
        }
        System.out.println(n);
        printNtoOne(n-1);
    }
    public static void printBackTracking(int i,int n) {
        if(i<1){
            return;
        }
        printBackTracking(i-1, n);
        System.out.println(i);
        
    }
    public static void printBackTracking2(int i,int n){
        if(i>n){
            return;
        }
        printBackTracking2(i+1,n);
        System.out.println(i);
    }
    public static void printNSum(int i,int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }
        printNSum(i-1, sum+i);
    }
    public static int functionalRecursion(int n){
        if(n==0) return 0;
        return n+functionalRecursion(n-1);
    }
    public static int factorial(int n){
        if(n==0) return 1;
        return n*factorial(n-1);
    }
    public static void reverseArray(int[] arr,int l,int r){
        if(l>=r) return ;
        swap(arr, l, r);
         reverseArray(arr, l+1, r-1);

    }
    public static void reverseArray2(int[] arr,int i){
        if(i>=arr.length/2) return;
        swap(arr, i, arr.length-i-1);
        reverseArray2(arr, i+1);
    }
    public static void swap(int[] arr,int i,int j){
        int temp=arr[j];
        arr[j]=arr[i];
        arr[i]=temp;
    }
    public static boolean  palindrome(String palindrome,int i){
        if(i>=palindrome.length()/2) return true;
        if(palindrome.charAt(i)!=palindrome.charAt(palindrome.length()-i-1)) return false;
        return palindrome(palindrome, i+1);

    }
    public static int fibonacci(int n){
        if(n<=1) return n;
        return fibonacci(n-1)+fibonacci(n-2);
    }
    public static void main(String[] args) {
        // print(1, 5);
        // printLinearly(1, 6);
        // printNtoOne(6);
        //printBackTracking(3, 3);
        //printBackTracking2(1, 3);
        //printNSum(4, 0);
        // int fact=factorial(5);
        // System.out.println(fact);
        // int[] arr={1,2,3,4,5};
        // reverseArray2(arr, 0);
        // for (int elem : arr) {
        //     System.out.print(elem);
        // }
        // boolean isPalindrome=palindrome("MADSM", 0);
        // System.out.println(isPalindrome);
        int n=fibonacci(5);
        System.out.println(n);
    }
}