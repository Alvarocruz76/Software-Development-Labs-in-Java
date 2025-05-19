import java.sql.*;
import java.util.Scanner;

public class GetEmployeesPayroll {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employeeData";
        String user = "root";
        String password = "Potato1234?";
        StringBuilder output = new StringBuilder("");
        String sqlcommand = "SELECT e.Fname, e.Lname, e.email, jt.job_title, e.empid " +
                "FROM employees e  " +
                "JOIN employee_job_titles ejt ON e.empid = ejt.empid " +
                "JOIN job_titles jt ON ejt.job_title_id = jt.job_title_id  " +
                "ORDER BY e.empid ; ";

        try (Connection myConn = DriverManager.getConnection(url, user, password)) {
            Statement myStmt = myConn.createStatement();
            Payroll payroll = new Payroll(); // Create an instance of Payroll

            output.append("\nEMPLOYEE PAYROLL REPORT by Edwin Lin\n");
            ResultSet myRS = myStmt.executeQuery(sqlcommand);
            while (myRS.next()) {
                output.append("Name= " + myRS.getString("e.Fname") + " " + myRS.getString("e.Lname") + "\t");
                output.append("Title=" + myRS.getString("jt.job_title") + "     " + myRS.getString("e.email") + "\n");

                // Get payroll data for this employee
                output.append(payroll.getPayByMonth(myRS.getInt("e.empid"), myConn)); 

                // Print the output for the current employee
                System.out.print(output.toString());
                output.setLength(0);
            }
            myConn.close();
        } catch (Exception e) {
            System.out.println("ERROR " + e.getLocalizedMessage());
        }

        System.out.println("\nPress Enter to clear console screen...\n");
        Scanner myScann = new Scanner(System.in);
        String str = myScann.nextLine();
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
