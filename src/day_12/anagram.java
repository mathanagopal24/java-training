package day_12;
public class anagram{
    public void check_anogram(char[] v1,char[] v2)
    {
        int count=0,n= v1.length;
        if(n== v2.length){
            for(int i=0;i< n;i++){


                for(int j=0;j<n;j++){
                    if(v1[i]==v2[j]){
                        count++;
                    }
                }
            }
            if(count==n){
                System.out.println("Element is anagram");
            }
            else{
                System.out.println("Elements are not a anagram");
            }
        }
        else{
            System.out.println("Elements are not a anagram");
        }

    }
        public static void main(String[] args) {
            String name1 = "god";
            String name2 = "dog";
            char[] v1 = name1.toCharArray();
            char[] v2 = name2.toCharArray();
            anagram  naveen =new anagram();
            naveen.check_anogram(v1,v2);
        }
}
