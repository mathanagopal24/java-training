import java.util.Scanner;
class Conditional {
 public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
System.out.print("Enter A value: ");
 int a =sc.nextInt();
if (90<a){
System.out.println("GREATER THAN 90");
}
else if (50<a){
System.out.println("GREATER THAN 50");
}
else if(10<a){
System.out.println("GREATER THAN 10");
}
else{
System.out.println("LESSER THAN 10");
}
sc.close();
   }
}












