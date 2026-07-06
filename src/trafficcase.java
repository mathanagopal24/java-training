import java.util.Scanner;

class Trahffic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Signal: ");
        String a = sc.nextLine().toLowerCase(); 
        switch (a) {
            case "red":
                System.out.println("STOP");
                break;
            case "yellow":
                System.out.println("WAIT");
                break;
            case "green":
                System.out.println("GO");
                break;
            default:
                System.out.println("INVALID INPUT");
        }

        sc.close();
    }
}
