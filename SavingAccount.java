public class SavingAccount {
    public double balance;
    public double interestRate = 0.01;
    public String name;

    public void displayCostomer(){
        System.out.println("Costomer: "+ name);
        System.out.println("interestRate: "+interestRate );
        System.out.println("balance: "+balance);


    }//end method displayCostomer
}//end class savingAccount