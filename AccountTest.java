public class AccountTest {
    public static void main(String[]args){

        SavingAccount sa0001 = new SavingAccount();
        sa0001.balance = 1000;
        sa0001.name = "fardan";
        sa0001.interestRate = 0.02;
        sa0001.displayCostomer();

        SavingAccount sa0002 = new SavingAccount();
        sa0002.balance = 2000;
        sa0002.name = "rahman";
        sa0002.interestRate = 0.01;
        sa0002.displayCostomer();

    
    }//end metod main
}//end class accounTest