import java.util.*;

interface utility {
        public void get_details();
        public void set_details();
    }

public class Main {
    static void menu(){
        System.out.println("_________main menu___________");
        System.out.println();
        System.out.println("1. add showroom    2.add empolyee     3.add cars ");
        System.out.println();
        System.out.println("4.get showroom     5.get employee     6.get cars");
        System.out.println();
        System.out.println("________enter 0 to EXIT_______");
    }

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    Showroom showroom[] = new Showroom[5];
    Employee employee[] = new Employee[5];
    Car car[] = new Car[5];

    int showroom_count = 0 ;
    int employee_count = 0 ;
    int cars_count = 0 ;

    int choice = 100 ;
   
    while (choice != 0){
        menu();
        choice = sc.nextInt();
        while(choice != 9 && choice != 0){
            switch (choice){
                case 1 :
                    showroom[showroom_count] = new Showroom();
                    showroom[showroom_count].set_details();
                    showroom_count ++;
                    System.out.println();
                    System.out.println("1 . add new showroom ");
                    System.out.println("9 . back to main menu");
                    System.out.println("0 . main menu");
                    choice=sc.nextInt();
                    break;
                case 2 :
                    employee[employee_count] = new Employee();
                    employee[employee_count].set_details();
                    employee_count ++;
                    System.out.println();
                    System.out.println("2 . add new employee ");
                    System.out.println("9 . back to main menu");
                    System.out.println("0 . main menu");
                    choice=sc.nextInt();
                    break;
                case 3 :
                    car[cars_count] = new Car();
                    car[cars_count].set_details();
                    cars_count ++;
                    System.out.println();
                    System.out.println("1 . add new car ");
                    System.out.println("9 . back to main menu");
                    System.out.println("0 . main menu");
                    choice=sc.nextInt();
                    break;
                case 4 :
                    for (int i = 0 ;i < showroom_count;i ++){
                        showroom[i].get_details();
                        System.out.println();
                        System.out.println();
                    }
                    System.out.println();
                    System.out.println("9 . back to main menu");
                    System.out.println("0 . to exit");
                    choice = sc.nextInt();
                    break ;
                case 6 :
                    for (int i = 0 ;i < cars_count;i ++){
                        car[i].get_details();
                        System.out.println();
                        System.out.println();
                    }
                    System.out.println();
                    System.out.println("9 . back to main menu");
                    System.out.println("0 . to exit");
                    choice = sc.nextInt();
                    break ;
                case 5 :
                    for (int i = 0 ;i < employee_count;i ++){
                        employee[i].get_details();
                        System.out.println();
                        System.out.println();
                    }
                    System.out.println();
                    System.out.println("9 . back to main menu");
                    System.out.println("0 . to exit");
                    choice = sc.nextInt();
                    break ;
                default :
                System.out.println("enter valid input !");
                break ;
            }
        }
        
    }
    
}
}