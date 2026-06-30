import java.util.Scanner;

class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // initialize the values
        String orgname = "Card";
        int pin = 123;
        int bal = 10000;

        System.out.print("INSERT YOUR ATM CARD OR ACCOUNT NUMBER:");
        String userin = sc.nextLine();

        // check the username
        if (userin.equals(orgname)) {
            System.out.print("ENTER THE PIN NUMBER:");
            int pinin = sc.nextInt();

            // check pin
            if (pinin == pin) {
                System.out.print("ENTER THE AMOUNT:");
                int amount = sc.nextInt();

                // check balance and limit
                if (amount > bal) {
                    System.out.println("UNAVAILABLE BALANCE!!!! ");
                } else {
                    System.out.println("COLLECT YOUR CASH $$");

                    // update the balance
                    bal = bal - amount;
                    System.out.println("ACCOUNT BALANCE: " + bal);
                }
            } else {
                System.out.println("     INVALID PIN!!!!    ");
            }
        } else {
            System.out.println("     INVALID DETAILS!!!!    ");
        }

        sc.close();
    }
}
