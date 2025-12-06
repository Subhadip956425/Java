

import java.util.*;
public class Firstproject {
    
    EmployeeService service=new EmployeeService();
    static boolean ordering = true;
    public static void menu() {
    System.out.println("********************Welcome To Employee Management System ********** "
    + "\n1. Add Employee "
    + "\n2. View Employee "
    + "\n3. Update Employee "
    + "\n4. Delete Employee "
    + "\n5. View All Employee "
    + "\n6. Exist ");
    }
    public static void main(String[] Args) {
        try (Scanner sc = new Scanner(System.in)) {
            do {
                menu();
                System.out.println("Enter Your Choice");
                int choice = sc.nextInt();
            switch(choice) {
                
                case 1:
                System.out.println("Add Employee");
                break;
                case 2:
                System.out.println("View Employee");
                break;
                case 3:
                System.out.println("Update Employee");
                break;
                case 4:
                System.out.println("Delete Employee");
                break;
                case 5:
                System.out.println("View All Employee");
                break;
                case 6:
                System.out.println("Thank You For Using Application");
                break;


                default:
                System.out.println("Please Enter Valid Choice");
                break;
            }
   } while(ordering);
        }
}
}
