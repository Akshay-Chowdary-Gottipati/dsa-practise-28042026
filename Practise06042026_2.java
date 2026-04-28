public class Practise06042026_2{
    public static int longestTurbulent(int[] arr){
        int cur=1;
        int max=1;

        for(int i=1;i<arr.length;i++){
            if(i==1||(arr[i]>arr[i-1]&&arr[i-1]<arr[i-2])||(arr[i]<arr[i-1]&&arr[i-1]>arr[i-2])){
                cur++;
            }else if(arr[i-1]==arr[i]){
                cur=1;
            }else{
                cur=2;
            }
            max=Math.max(cur,max);
        }
        //if(arr.length=2){}
        return max;
    }
    public int maxTurbulenceSize(int[] arr) {
    int max = 1;
    int curr = 1;

    for(int i = 1; i < arr.length; i++){

        if(arr[i] == arr[i-1]){
            curr = 1;
        }
        else if(i == 1 ||
               (arr[i] > arr[i-1] && arr[i-1] < arr[i-2]) ||
               (arr[i] < arr[i-1] && arr[i-1] > arr[i-2])){
            curr++;
        }
        else{
            curr = 2;
        }

        max = Math.max(max, curr);
    }

    return max;
}
    public static void main(String[] args) {
        int arr[]={9,4,3,2,1};
        System.out.println(longestTurbulent(arr));
    }
}