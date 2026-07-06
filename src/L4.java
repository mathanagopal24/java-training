import java.util.Scanner;
class traffijc{
public static void main(String[] args){
int n = 29, i;
for (i = 2; i <= Math.sqrt(n); i++)
if (n % i == 0) break;
System.out.println((n > 1 && i > Math.sqrt(n)) ? "Prime" : "Not Prime");}}