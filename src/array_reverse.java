import java.util.Scanner;
import java.util.Arrays;

class Array_reverse{
    public  void main (String[] args){
        String[] menu1 = {"Veg","Non veg","sweet","beverager"};
        String[] menu2 = new String[menu1.length];
        for(int i=0;i< menu1.length;i++){
            menu2[menu1.length-1-i]=menu1[i];

        }
        System.out.println("Reverse element in that array :" + Arrays.toString(menu2));
    }
}