import java.text.DecimalFormat;
import java.util.Scanner;

public class Account{

    private int customernumber;
    private int pinnumber;
    private double currentbalance;
    private double savingsbalance;

    Scanner input=new Scanner(System.in);

    DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");

    public Account(int customernumber,int pinnumber){
        this.customernumber=customernumber;
        this.pinnumber=pinnumber;
    }

    public Account(int customernumber,int pinnumber,double currentbalance, double savingsbalance){
        this.customernumber=customernumber;
        this.pinnumber=pinnumber;
        this.currentbalance=currentbalance;
        this.savingsbalance=savingsbalance;
    }

    public void SetCustomerNumber(int customernumber){
        this.customernumber=customernumber;
    }

    public int getCustomerNumber(){
        return customernumber;
    }

    public void SetPinNumber(int pinnumber){
        this.pinnumber=pinnumber;
    }

    public int getPinNumber(){
        return pinnumber;
    }

    public double getCurrentBalance(){
        return currentbalance;
    }

    public double getSavingsBalance(){
        return savingsbalance;
    }

    public void SavingsDeposit(){
        boolean end=false;
        while(!end){
            try {
                System.out.println("\nSavings Account Balance :"+moneyFormat.format(savingsbalance));
                System.out.println("\n Enter the amount you want to deposit into Savings Account");
                double amount=input.nextDouble();

                if((savingsbalance+amount)>=0 && amount>0){
                    System.out.println("\nTransaction Successful");
                    savingsbalance+=amount;
                    System.out.println("\n You Savings Account Balance is:"+savingsbalance);
                    end=true;
                }else{
                    System.out.println("\n Sorry, We cannot process your request ");
                }
            }catch (Exception e) {
                System.out.println("\n Invalid Choice");
                input.next();
            }
        }
    }

    public void CurrentDeposit(){
        boolean end=false;
        while(!end){
            try {
                System.out.println("\n Current Account Balance :"+moneyFormat.format(currentbalance));
                System.out.println("\n Enter the amount you want to deposit into Current Account");
                double amount=input.nextDouble();

                if((currentbalance+amount)>=0 && amount>0){
                    System.out.println("\nTransaction Successful");
                    currentbalance+=amount;
                    System.out.println("\n You Current Account Balance is:"+currentbalance);
                    end=true;
                }else{
                    System.out.println("\n Sorry, We cannot process your request ");
                }
            }catch (Exception e) {
                System.out.println("\n Invalid Choice");
                input.next();
            }
        }
    }

    public void SavingsWithdraw(){
        boolean end=false;
        while(!end){
            try {
                System.out.println("\nEnter the amount you want to withdraw");
                double amount=input.nextDouble();
                if((savingsbalance-amount)>=0 && amount>0){
                    savingsbalance-=amount;
                    System.out.println("\n Transaction Successful please wait");
                    System.out.println("\n Your Savings Balance is :" +savingsbalance);
                    end=true;
                }else{
                    System.out.println("\n Please Enter valid amount for withdrawl");
                }
            } catch (Exception e) {
                System.out.println("\n Invalid Choice");
                input.next();
            }
        }
    }

    public void CurrentWithdraw(){
        boolean end=false;
        while(!end){
            try {
                System.out.println("\nEnter the amount you want to withdraw");
                double amount=input.nextDouble();
                if((currentbalance-amount)>=0 && amount>0){
                    currentbalance-=amount;
                    System.out.println("\n Transaction Successful please wait");
                    System.out.println("\n Your Current Balance is :" +currentbalance);
                    end=true;
                }else{
                    System.out.println("\n Please Enter valid amount for withdrawl");
                }
            } catch (Exception e) {
                System.out.println("\n Invalid Choice");
                input.next();
            }
        }
    }

    public void TransferFunds(String AccountType){
        boolean end=false;
        while(!end){
            try {
                if(AccountType.equals("Current")){
                    System.out.println("\n Select the account you want to transferfunds");
                    System.out.println("\n 1.Savings");
                    System.out.println("\n 2.Exit");
                    System.out.println("\n Your Choice");
                    int choice=input.nextInt();
                    switch(choice){
                        case 1->{
                            System.out.println("\n Current Account Balance is: "+currentbalance);
                            System.out.println("\n Enter the amount to transfer to savings Account");
                            double amount=input.nextDouble();
                            if((currentbalance-amount)>=0 && amount>0 && (savingsbalance+amount)>=0){
                                System.out.println("\n Transaction Successful ");
                                currentbalance-=amount;
                                savingsbalance+=amount;
                                System.out.println("\n Savings Account Balance is :"+savingsbalance);
                                System.out.println("\n Current Account Balance is :"+currentbalance);
                                end=true;
                            }else{
                                System.out.println("\n Error enter valid amount to transfer");
                            }
                        }
                        case 2->{
                            return;
                        }
                        default->{
                            System.out.println("\n Enter a valid Choice");
                        }
                    }
                }else if(AccountType.equals("Savings")){
                    System.out.println("\n Select the account you want to transferfunds");
                    System.out.println("\n 1.Current");
                    System.out.println("\n 2.Exit");
                    System.out.println("\n Your Choice");
                    int choice=input.nextInt();
                    switch(choice){
                        case 1->{
                            System.out.println("\n Savings Account Balance is: "+savingsbalance);
                            System.out.println("\n Enter the amount to transfer to savings Account");
                            double amount=input.nextDouble();
                            if((savingsbalance-amount)>=0 && amount>0 && (currentbalance+amount)>=0){
                                System.out.println("\n Transaction Successful ");
                                savingsbalance-=amount;
                                currentbalance+=amount;
                                System.out.println("\n Savings Account Balance is :"+savingsbalance);
                                System.out.println("\n Current Account Balance is :"+currentbalance);
                                end=true;
                            }else{
                                System.out.println("\n Error enter valid amount to transfer");
                            }
                        }
                        case 2->{
                            return;
                        }
                        default->{
                            System.out.println("\n Enter a valid Choice");
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("\n Invalid Choice");
                input.next();
            }
        }
    }
}