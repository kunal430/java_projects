import java.util.Scanner;

public class Showroom implements utility{
    String showroom_name ;
    String showroom_adress ;
    String manager ;
    int no_of_cars = 0;
    int no_of_employes ;
    
    @Override
    public void set_details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Showroom Name - ");
        showroom_name = sc.nextLine();
        System.out.println("Enter Showroom Adress - ");
        showroom_adress = sc.nextLine();
        System.out.println("Enter Showroom Manager - ");
        manager = sc.nextLine();
        System.out.println("Enter number of cars- ");
        no_of_cars = sc.nextInt();
        System.out.println("Enter number of employees- ");
        no_of_employes = sc.nextInt();

        
    }
    @Override
    public void get_details(){
        System.out.println("Showroom Name - " + showroom_name );
        System.out.println("Showroom Adress - "+ showroom_adress);
        System.out.println("Showroom Manager - " +manager);
        System.out.println("No. of cars - "+no_of_cars);
        System.out.println("No. of employees - "+no_of_employes);
    }
}
