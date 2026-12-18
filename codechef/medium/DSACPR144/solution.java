import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- > 0){
		    Stack<Integer> stack = new Stack();
		    int x = sc.nextInt();
		    String s = sc.next();
		    char[] chars = new char[x];
		    for(int i=0;i<x;i++){
		        chars[i] = s.charAt(i);
		    }
		    for(char ch : chars){
		        if(Character.isDigit(ch))
		            stack.push(ch - '0');
		        else{
		            int op2 = stack.pop();
		            int op1 = stack.pop();
		            int res = 0;
		           
		            
		            switch(ch){
		                case '+':
		                    res = op1 + op2;
		                    break;
		                case '-' :
		                    res = op1 - op2;
		                    break;
		                case '*':
		                    res = op1 * op2;
		                    break;
		                    
		            }
		            stack.push(res);
		        }
		    }
		    System.out.println(stack.pop());
		}
	}
}
