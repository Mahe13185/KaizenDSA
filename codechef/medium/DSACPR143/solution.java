import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Stack<Character> stack = new Stack<>();
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		StringBuilder sb = new StringBuilder();
		while(t-- > 0){
		    String str = sc.next();
		    for (char ch : str.toCharArray()){
		        if(Character.isLetter(ch)){
		            sb.append(ch);
		        }
		        if(ch == '+' || ch =='-' || ch =='*' || ch =='/' || ch =='^' ){
		            stack.push(ch);
		        }
		        if(ch == ')'){
		            char op = stack.pop();
		            sb.append(op);
		        }
		    } 
		    System.out.println(sb.toString());
		    sb = new StringBuilder();
		}
	}
}
