import java.util.Scanner;
import java.util.UUID;

public class Employee extends Showroom implements utility {
    String emp_id ;
    String emp_name ;
    String emp_department ;
    int emp_age ;
    @Override
    public void set_details(){
        Scanner sc =new Scanner(System.in);
        System.out.println("___________ENTER EMPLOYEE DETAILS________");
        UUID uuid = UUID.randomUUID();
        emp_id = String.valueOf(uuid);
        System.out.println("Enter employee name - ");
        emp_name = sc.nextLine();
        System.out.println("Enter emplyee department - ");
        emp_department = sc.nextLine();
        System.out.println("Enter employee age - ");
        emp_age = sc.nextInt();

        
    }
    public void get_details(){
        System.out.println("Employee ID - "+emp_id);
        System.out.println("Employee Name - "+emp_name);
        System.out.println("Employee Department - "+emp_department);
        System.out.println("Emloyee Age - "+emp_age);
    }
}
