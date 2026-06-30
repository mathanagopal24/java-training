import java.util.Scanner;
class  Check{
  public static void main(String[] args){
  String user="MATHAN";
  String password="123";
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter the username:");
  String u=sc.nextLine();
  
  System.out.print("Enter the password:");
  String p=sc.nextLine();
System.out.println();
  if(user.equals(u) && password.equals(p)){
       System.out.print(".....Welcome Back.....");
         }

  else{
       System.out.print("INVALID USER OR PASSWORD!!!");
}
sc.close();
   
}
}