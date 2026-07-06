class Dulpicate{
    public static void main(String[] args){
        String[] arr ={"richu","naveen","joshna","rithanya","joshna"};
        Dulpicate naveen = new Dulpicate();
        System.out.println(naveen.richu(arr));

    }
    public String richu(String[] arr) {
       for (int i=0;i<arr.length;i++){
           for(int j=i+1;j<arr.length;j++){
               if(arr[i].equals(arr[j])){
                   return arr[j];

               }
           }
       }
       return "Null";
    }
}
