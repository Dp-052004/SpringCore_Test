package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(DataBaseConnections.class);

        EmployeeDataBaseOperations operations =
                context.getBean(EmployeeDataBaseOperations.class);

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Database Menu =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Get Employee By ID");
            System.out.println("4. Update Salary By Dept No");
            System.out.println("5. Delete Employee By ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    operations.insertDetails();
                    break;

                case 2:
                    operations.viewAllDetailsofEmployees();
                    break;

                case 3:
                    operations.getEmployeeDetailsByUsingId();
                    break;

                case 4:
                    operations.updateSalaryByDeptNo();
                    break;

                case 5:
                    operations.deleteDetailByUsingId();
                    break;

                case 6:
                    System.out.println("Exiting application...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
