import java.util.Scanner;

class atm_mechine{
    float balance ;
    int pin  = 1234;

    public void check_pin(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter pin");
        int enterd_pin = sc.nextInt();

        if (enterd_pin == pin){
            menu();
        }else {
            System.out.println("invalid pin");
            check_pin();
        }
        
        sc.close();
    }

    public void menu(){
        System.out.println("-------------x-------------");
        System.out.println("select any 1 option = ");
        System.out.println("1. check balance");
        System.out.println("2. Withdraw money");
        System.out.println("3 .Diposit money");
        System.out.println("4 .Exit");
        System.out.println("-------------x-------------");

        Scanner sc = new Scanner(System.in);

        int selector = sc.nextInt();

        if (selector == 1) {
            check_balance();
        }else if(selector ==2 ) {
            withdraw_money();
        }else if(selector == 3 ){
            diposit_money();
        }else if(selector ==4){
        System.out.println("exited : ");
            return ;
        }else{
            System.out.println("invalid input");
            menu();
        }
        sc.close();

    }
    public void check_balance(){
        System.out.println("a/c balance is = "+balance);
        menu();
    }

    public void withdraw_money(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount : ");
        float amount = sc.nextFloat();
        

        if (amount > balance){
            System.out.println("insufuciant balance!");
        }else{
            balance = balance - amount ;
            System.out.println("money withdrawn succesfully");
            System.out.println("a/c balance : "+balance);
        }
        menu();
        sc.close();
    }

    public void diposit_money(){
        System.out.println("Enter amount : ");
        Scanner sc =new Scanner(System.in);
        float amount = sc.nextFloat();
        balance = balance + amount;
        System.out.println("money diposited succesfully");
        System.out.println("a/c balance : "+balance);
        menu();
        sc.close();        
    }

}