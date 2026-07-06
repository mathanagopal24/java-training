package Day_11;
import java.util.Scanner;
 class Armstrong {
     public static void main(String[] args){

         Scanner sc = new Scanner(System.in);
         System.out.print("Enter the number:");
         int num = sc.nextInt();

         Armstrong naveen =new Armstrong();

         int digits = naveen.no_of_digit(num);
         int arms = naveen.arm(num,digits);

         if(num==arms){
             System.out.println("The given number is an armstrong number");

         }
         else {
             System.out.println("No,The given number is not an armstrong number");
         }
     }
     public int no_of_digit(int num){
         int duplicate=num,digit=0;
         while(duplicate>0){
             duplicate=duplicate/10;
             digit++;
         }
         return digit;
     }
     public int arm(int num,int digits){
         int arm=0;
         while(num>0){
             arm =arm +(int)Math.pow((num%10),digits);
             num=num/10;
         }
         return arm;
     }
}
