import java.util.Arrays;
class Zero{
    public static void main (String[] args){
        int[] num1={2,0,3,0,9,6,0,6,5,8,0,7,0,10,0,0,0,5};
        int[] num2=new int[num1.length];
        int right =0,left =num1.length-1;

        for(int i=0;i< num1.length;i++){
            if(num1[i]!=0){
                num2[right]=num1[i];
                right++;
            }
            else{
                num2[left]=num1[i];
                left--;
            }
        }
        System.out.println(Arrays.toString(num2));
    }
}

