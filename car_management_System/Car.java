import java.util.Scanner;

public class Car extends Showroom implements utility {
    String car_name ;
    String car_color ;
    String car_fule_type ;
    int car_price ;
    String car_transmission_type ;
    String car_type ;

    @Override
    public void set_details(){
        Scanner sc =new Scanner(System.in);
        System.out.println("___________ENTER CAR DETAILS________");
        System.out.println("Enter car name - ");
        car_name = sc.nextLine();
        System.out.println("Enter car color - ");
        car_color = sc.nextLine();
        System.out.println("Enter car fule type (petrol/diesel) - ");
        car_fule_type = sc.next();
        System.out.println("Enter car price - ");
        car_price= sc.nextInt();
        System.out.println("Enter car transmission type (Automatic/Manual) - ");
        car_transmission_type =sc.next();
        System.out.println("Enter car type(Sedan/SUV/HatchBack) - ");
        car_type = sc.next();


    
    }
    @Override
    public void get_details(){
        System.out.println("car name - "+car_name);
        System.out.println("car color- "+car_color);
        System.out.println("car fule type - "+car_fule_type);
        System.out.println("car type - "+car_type);
        System.out.println("car transmission type - "+car_transmission_type);
        System.out.println("car price - "+car_price);
    }
}
