import java.sql.*;

public class Payroll {

    // Default constructor
    public Payroll() {

    }

    // This method is called to retrieve payroll data for an employee by their empID
    public StringBuilder getPayByMonth(int empID, Connection myConn) {
        StringBuilder SB_output = new StringBuilder("");

        String sqlcommand1 = "SELECT p.empid, p.pay_date, p.earnings, p.fed_tax, " +
                "p.fed_med, p.fed_SS, p.state_tax, p.retire_401k, p.health_care " +
                "FROM payroll p " +
                "WHERE p.empid = ? " + 
                "ORDER BY p.pay_date;";

        try (PreparedStatement myStmt = myConn.prepareStatement(sqlcommand1)) {
            myStmt.setInt(1, empID);  
            ResultSet myRS1 = myStmt.executeQuery();

            SB_output.append("\tEMP ID\tPAY DATE\tGROSS\tFederal\tFedMed\tFedSS\tState\t401K\tHealthCare\n");

            while (myRS1.next()) {
                SB_output.append("\t" + myRS1.getString("p.empid") + "\t");
                SB_output.append(myRS1.getDate("p.pay_date") + "\t" + myRS1.getDouble("p.earnings") + "\t");
                SB_output.append(myRS1.getDouble("p.fed_tax") + "\t" + myRS1.getDouble("p.fed_med") + "\t");
                SB_output.append(myRS1.getDouble("p.fed_SS") + "\t" + myRS1.getDouble("p.state_tax") + "\t");
                SB_output.append(myRS1.getDouble("p.retire_401k") + "\t" + myRS1.getDouble("p.health_care") + "\n");
            }
        } catch (SQLException e) {
            System.out.println("ERROR " + e.getLocalizedMessage());
        }

        return SB_output;
    }
}
