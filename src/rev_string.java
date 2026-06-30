import java.util.Scanner;
class Rev{
    static void main(){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the name:");
        String str= sc.nextLine();
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.print(reversed);
    }
}