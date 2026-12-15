public class GenericBoundCheck {
 static class Base implements Comparable<Base> {final int n;Base(int n){this.n=n;}public int compareTo(Base b){return Integer.compare(n,b.n);}}
 static class Sub extends Base {Sub(int n){super(n);}}
 public static void main(String[]args){Sub a=new Sub(1),b=new Sub(3),c=new Sub(2);if(MaximumDemo.maximum(a,b,c)!=b)throw new AssertionError("supertype Comparable");
 for(int i=0;i<3;i++){try{MaximumDemo.maximum(i==0?null:1,i==1?null:2,i==2?null:3);throw new AssertionError("null must be rejected");}catch(NullPointerException expected){}}
 System.out.println("PASS: supertype Comparable and 3 explicit null contracts");}
}
