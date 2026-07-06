package day_12;

public class Mine {
    int Account_bal;
    int FD_bal;
    int Debit;

    public int Account_debit(int Account_bal,int Debit) {
        if( Debit <0){
            System.out.println("Invalid amount");
            return Account_bal;
        }
        else if (Account_bal > Debit) {
            Account_bal = Account_bal - Debit;
            System.out.println("Account balance:" + Account_bal);
            return Account_bal;
        }
        else{
            System.out.println("Insuffcient balance!!!");
            return Account_bal;
        }
    }
    public int fdamount_depit(int FD_bal,int Debit){
        if( Debit <0){
            System.out.println("Invalid amount");
            return FD_bal;
        }else if(FD_bal>Debit ) {
            FD_bal = FD_bal - Debit;
            System.out.println ("Fixed Depsite Account balance:" + FD_bal);
            return FD_bal;
        }
        else{
            System.out.println("Insuffcient balance!!!");
            return FD_bal;
        }
    }
    public void check_account(int Account_bal,int FD_bal ){
        System.out.println("Account balance:"+Account_bal);
        System.out.println("FD depsite balance:"+FD_bal);
    }
    public static void main(String[] args){

        Mine ramya =new Mine();
        ramya.Account_bal=1389786;
        ramya.FD_bal=50000;

        Mine naveen =new Mine();
        naveen.Account_bal=4;
        naveen.FD_bal=5000;

        ramya.check_account(ramya.Account_bal, ramya.FD_bal);
        naveen.check_account(naveen.Account_bal, naveen.FD_bal);
        ramya.Account_debit(ramya.Account_bal, 1000);
    }
}
