package day_13;
import java.util.Scanner;
class countChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.print("enter the word to count:");
        String s = sc.nextLine();
        String alpa = "qwertyuiopasdfghjklxcvbnmz";
        char[] aplaa = alpa.toCharArray();
        for (int z = 0; z < aplaa.length; z++) {
            if (alpa.contains(aplaa[z].toString())) {
                count++;
            }
        }
        if (count==29) {
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}
