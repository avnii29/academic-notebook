
import java.sql.*;
import java.util.*;

class StudentDB {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college", "root", "password");

        while (true) {
            System.out.println("\n1.Insert  2.Display  3.Update  4.Delete  5.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter id and name: ");
                int id = sc.nextInt();
                String name = sc.next();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student VALUES(?,?)");
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.executeUpdate();
            }

            else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM student");

                while (rs.next())
                    System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }

            else if (ch == 3) {
                System.out.print("Enter id and new name: ");
                int id = sc.nextInt();
                String name = sc.next();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE student SET name=? WHERE id=?");
                ps.setString(1, name);
                ps.setInt(2, id);
                ps.executeUpdate();
            }

            else if (ch == 4) {
                System.out.print("Enter id: ");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM student WHERE id=?");
                ps.setInt(1, id);
                ps.executeUpdate();
            }

            else if (ch == 5) {
                con.close();
                break;
            }
        }
    }
}
