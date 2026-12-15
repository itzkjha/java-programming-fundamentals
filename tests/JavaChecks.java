import java.util.*;
public class JavaChecks {
 static int checks; static void check(boolean b,String s){checks++;if(!b)throw new AssertionError(s);}
 public static void main(String[]args){
 if(args.length>0&&args[0].equals("null")){check(!Exercise1_PalindromeRecursion.testPalindrome(null),"null should return false");return;}
 if(args.length>0&&args[0].equals("large")){check(Exercise1_PalindromeRecursion.testPalindrome("a".repeat(100000)),"large palindrome");return;}
 if(args.length>0&&args[0].equals("unicode")){check(Exercise1_PalindromeRecursion.testPalindrome("😀a😀"),"Unicode codepoints");return;}
 if(args.length>0&&args[0].equals("cycle")){Node<Integer>a=new Node<>(1);a.next=a;try{MiddleOfList.findMiddle(a);throw new AssertionError("cycle accepted");}catch(IllegalArgumentException expected){}return;}
 check(Exercise1_PalindromeRecursion.testPalindrome(""),"empty");check(Exercise1_PalindromeRecursion.testPalindrome("a"),"single");check(Exercise1_PalindromeRecursion.testPalindrome("abba"),"even");check(Exercise1_PalindromeRecursion.testPalindrome("radar"),"odd");check(!Exercise1_PalindromeRecursion.testPalindrome("hello"),"not palindrome");check(!Exercise1_PalindromeRecursion.testPalindrome("Aa"),"case sensitive");
 check(MaximumDemo.maximum(1,3,2)==3,"integer max");check(MaximumDemo.maximum(-1,-3,-2)==-1,"negative max");check(MaximumDemo.maximum(2,2,2)==2,"ties");check(MaximumDemo.maximum("a","z","m").equals("z"),"string max");
 check(MiddleOfList.findMiddle(null)==null,"empty list");for(int n=1;n<=20;n++){Node<Integer>h=new Node<>(0),tail=h;for(int i=1;i<n;i++){tail.next=new Node<>(i);tail=tail.next;}check(MiddleOfList.findMiddle(h).data==n/2,"middle "+n);}
 System.out.println("PASS: "+checks+" baseline/regression assertions");
 }
}
