import java.util.Scanner;
class Traffic {
 public static void main(String[] args){
 Scanner sc = new Scanner(System.in);
System.out.print("Enter Signal: ");
 String a =sc.nextLine();
if (a.equalsIgnoreCase("red")){
System.out.println("STOP");
}
else if (a.equalsIgnoreCase("yellow")){
System.out.println("WAIT");
}
else if(a.equalsIgnoreCase("green")){
System.out.println("GO");
}

else {
System.out.println("INVALID INPUT");
}

sc.close();
   }
}
