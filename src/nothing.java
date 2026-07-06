import java.util.Arrays;
class Nothings {
     public static void main(String[] args){
        String[] name ={"ramya","kishore","saniya","priya","mathanagopal"};
        int max = 0;
        String naveen=new String();
        for(int i=0;i<name.length;i++){
            if (max < name[i].length()) {
                max=name[i].length();
                naveen =name[i];
            }
        }
        System.out.print(naveen);
    }
}
