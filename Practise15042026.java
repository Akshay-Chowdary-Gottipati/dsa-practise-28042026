
import java.util.HashMap;

public class Practise15042026{
    public static void duplicateElementsII(int[] arr){
        int L=0;
        int count=0;
         HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])>2&&!map.isEmpty()){
                
            }
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);

        }
       System.out.println( map.get(1));
        System.out.println(map);

        

    }
    public static void main(String[] args) {
        int[] arr={1,1,1,2,2,3};
        duplicateElementsII(arr);
    }
}