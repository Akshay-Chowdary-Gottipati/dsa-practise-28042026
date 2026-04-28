
import java.util.Stack;

public class Practise14042026{
    public static int[] asteroidCollision(int[] arr){
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        for(int i:arr){
            stack1.push(i);
        }
        for(int i=0;i<arr.length;i++){
            int a=stack1.pop();
            int b=stack1.peek();
            if(stack1.size()==1){
                stack2.push(stack1.pop());
                break;
            }
            else if(a>0&&b<0||b>0&&a<0){
                int c=Math.abs(a);
                int d=Math.abs(b);
                if(c>d){
                    stack2.push(a);
                    stack1.pop();
                }else{
                    stack2.push(b);
                    stack1.pop();
                }
            }else{
                stack2.push(stack1.pop());
            }
        }
        int[] arr2= new int[stack2.size()];
        System.out.println(stack2);
        for(int i=0;i<=stack2.size();i++){
            arr2[i]=stack2.pop();
        }
        return arr2;
        
    }
    public static int[] asteroid(int[] arr){
        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<arr.length;i++){
            while(!stack.isEmpty()&&stack.peek()>0&&arr[i]<0){
                if(Math.abs(stack.peek())<Math.abs(arr[i])){
                    stack.pop();
                    continue;
                }else if (Math.abs(stack.peek())==Math.abs(arr[i])) {
                    stack.pop();
                }
                arr[i]=0;
                break;
            }
            if(arr[i]!=0){
                stack.push(arr[i]);
            }
            
        }
        int[] result = new int[stack.size()];
        for(int i=stack.size()-1;i>=0;i--){
            result[i]=stack.pop();

        }
        return result;
    }
     public static  boolean isPalindrome(String s) {
        int L=0;
        int R=s.length()-1;
        while(L<R){
            char l=s.charAt(L);
            char r=s.charAt(R);
            if(!Character.isLetterOrDigit(l)){
                L++;
            }
            if(!Character.isLetterOrDigit(r)){
                R--;
            }
            if(s.toLowerCase().charAt(L)!=s.charAt(R)){
                return false;
            }
            L++;
            R--;
        }
        return true;
    }
    public static void main(String[] args){
        int[] arr={3,5,-6,2,-1,4};
        String s="A man, a plan, a canal: Panama";
        
        boolean is = isPalindrome(s);
        System.out.println(is);
        
        
    }
}