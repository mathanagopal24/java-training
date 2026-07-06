import java.util.Scanner;
class Conditionalb {
 public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
System.out.print("Enter Mark: ");
 int a =sc.nextInt();
if (90<a && a<101){
System.out.println("A GRADE");
}
else if (80<a && a<91){
System.out.println("B GRADE");
}
else if(64<a && a<81){
System.out.println("C GRADE");
}
else if(-1<a && a<65){
System.out.println("FAIL");
}
else {
System.out.println("INVALID INPUT");
}

sc.close();
   }
}


