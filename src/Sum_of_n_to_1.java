import java.util.Arrays;
import java.util.Scanner;
class Arrary {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int [ ] arr=new int[5];
        for(int x=1;x<5+1;x++){
            System.out.print("Enter the num" + x +":");
            arr[ x-1 ] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
    }
}