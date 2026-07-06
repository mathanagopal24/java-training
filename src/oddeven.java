import java.util.Scanner;
class Conditionals {
 public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
System.out.print("Enter the value: ");
 int a =sc.nextInt();
if (0<a){
if (a%2==0){
System.out.println("POSITIVE EVEN");
}
else{
System.out.println("POSITIVE ODD");
}
}
else if(a<0){
if(a%2==0){
System.out.println("NEGATIVE EVEN");
}
else {
System.out.println("NEGATIVE ODD");
}
}
else{
System.out.println("VALUE IS 0");
}

sc.close();
   }
}


