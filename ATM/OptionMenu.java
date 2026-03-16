import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class OptionMenu {
    
    Scanner menu=new Scanner(System.in);
    DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");
    HashMap<Integer,Account> map=new HashMap<>();

    public void getAccountType(Account acc){
        boolean end=false;
        while(!end){
            try {
                System.out.println("\n Enter Account type you wanted to access");
                System.out.println("\n 1.Current ");
                System.out.println("\n 2.Savings ");
                System.out.println("\n 3.Exit");
                System.out.println("\n Choice: ");
                int input=menu.nextInt();
                switch(input){
                    case 1->{
                        getCurrent(acc);
                        end=true;
                    }
                    case 2->{
                        getSavings(acc);
                        end=true;
                    }
                    case 3->{
                        end=true;
                    }
                    default->{
                        System.out.println("\n Enter a valid choice");
                    }
                }
            } catch (Exception e) {
                System.out.println("\nInvalid Choice.");
				menu.next();
            }
        }
    }

    public void getCurrent(Account acc){
        boolean end=false;
        while(!end){
            try {
                System.out.println("\n Enter any one of the process you want to Current Account");
            System.out.println("\n 1.View Balance ");
            System.out.println("\n 2.Deposit Money ");
            System.out.println("\n 3.Withdraw Money ");
            System.out.println("\n 4.Transfer Funds ");
            System.out.println("\n 5.Exit");
            System.out.println("\n Your Choice: ");
            int input= menu.nextInt();
            switch(input){
                case 1->{
                    System.out.println("\nCheckings Account Balance: " + moneyFormat.format(acc.getCurrentBalance()));
                    end=true;
                }
                case 2->{
                    acc.CurrentDeposit();
                    end=true;
                }
                case 3->{
                    acc.CurrentWithdraw();
                    end=true;
                }
                case 4->{
                    acc.TransferFunds("Current");
                    end=true;
                }
                case 5->{
                    end=true;
                }
                default->{
                    System.out.println("\n Enter a valid choice");
                    end=true;
                }
            }
            } catch (Exception e) {
                System.out.println("\nInvalid Choice.");
				menu.next();
            }
        }
    }

    public void getSavings(Account acc){
        boolean end=false;
        while(!end){
            try {
                System.out.println("\n Enter any one of the process you want to Savings Account");
                System.out.println("\n 1.View Balance ");
                System.out.println("\n 2.Deposit Money ");
                System.out.println("\n 3.Withdraw Money ");
                System.out.println("\n 4.Transfer Funds ");
                System.out.println("\n 5.Exit");
                System.out.println("\n Your Choice: ");
                int input= menu.nextInt();
                switch(input){
                    case 1->{
                        System.out.println("\nSavings Account Balance: " + moneyFormat.format(acc.getSavingsBalance()));
                        end=true;
                    }
                    case 2->{
                        acc.SavingsDeposit();
                        end=true;
                    }
                    case 3->{
                        acc.SavingsWithdraw();
                        end=true;
                    }
                    case 4->{
                        acc.TransferFunds("Savings");
                        end=true;
                    }
                    case 5->{
                        end=true;
                    }
                    default->{
                        System.out.println("\n Enter a valid choice");
                        end=true;
                    }
                }
            } catch (Exception e) {
                System.out.println("\nInvalid Choice.");
				menu.next();
            }
        }
    }

    public void MainMenu() throws IOException{
        map.put(1234, new Account(1234, 1005,1000,5000));
        map.put(4567,new Account(4567,2005,10000,500));
        boolean end=false;
        while(!end){
            try {
                System.out.println("\n Welcome to ATM ");
                System.out.println("\n 1.Login");
                System.out.println("\n 2.Create Account");
                System.out.println("\n Your Choice: ");
                int input=menu.nextInt();
                switch(input){
                    case 1->{
                        Login();
                        end=true;
                    }
                    case 2->{
                        createAccount();
                        end=true;
                    }
                    default->{
                        System.out.println("\n Invalid Choice");
                    }
                }
            } catch (IOException e) {
                System.out.println("\n Something went Wrong");
                menu.next();
            }
        }
        System.out.println("\nThank You for using this ATM.\n");
		menu.close();
		System.exit(0);
    }

    public void Login(){
        boolean end=false;
        int customernumber;
        int pinnumber;
        while(!end){
            try {
                System.out.println("\n Enter your customer number");
                customernumber=menu.nextInt();
                System.out.println("\n Enter your pinnumber");
                pinnumber=menu.nextInt();
                if(map.containsKey(customernumber)){
                    Account acc=(Account) map.get(customernumber);
                    if(pinnumber==acc.getPinNumber()){
                        getAccountType(acc);
                        break;
                    }
                }
                if(!end){
                    System.out.println("\n Enter a Valid customer number");
                }
            } catch (Exception e) {
                System.out.println("\n Something went Wrong");
                menu.next();
            }
        }
    }

    public void createAccount() throws IOException {
        int cst_no = 0;
        boolean validCustomerNumber = false;
        while (!validCustomerNumber) {
            try {
                System.out.println("\nEnter your customer number ");
                cst_no = menu.nextInt();
                if (map.containsKey(cst_no)) {
                    System.out.println("\nThis customer number is already registered.");
                } else {
                    validCustomerNumber = true; 
                }
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid Choice. Please enter numbers only.");
                menu.next();
            }
        }
        System.out.println("\nEnter PIN to be registered");
        int pin = menu.nextInt();
        map.put(cst_no, new Account(cst_no, pin));
        System.out.println("\nYour new account has been successfully registered!");
        System.out.println("\nRedirecting to login.............");
        Login();
    }
}
