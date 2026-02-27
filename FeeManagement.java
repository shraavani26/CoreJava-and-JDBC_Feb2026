package database;

import java.sql.*;
import java.util.Scanner;

public class FeeManagement {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        while (true) {
            System.out.println("\n===== FEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Fee");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateFee(); break;
                case 4: deleteStudent(); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid Choice!");
            }
        }
    }

    // CREATE
    static void addStudent() throws Exception {
        Connection con = DBConnection.getConnection();

        System.out.print("Enter Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Total Fee: ");
        double total = sc.nextDouble();

        System.out.print("Enter Paid Fee: ");
        double paid = sc.nextDouble();

        double due = total - paid;

        String sql = "INSERT INTO students(name, course, total_fee, paid_fee, due_fee) VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, course);
        ps.setDouble(3, total);
        ps.setDouble(4, paid);
        ps.setDouble(5, due);

        ps.executeUpdate();
        System.out.println("Student Added Successfully!");
    }

    // READ
    static void viewStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | "
                    + rs.getString("name") + " | "
                    + rs.getString("course") + " | "
                    + rs.getDouble("total_fee") + " | "
                    + rs.getDouble("paid_fee") + " | "
                    + rs.getDouble("due_fee"));
        }
    }

    // UPDATE
    static void updateFee() throws Exception {
        Connection con = DBConnection.getConnection();

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Additional Paid Amount: ");
        double paid = sc.nextDouble();

        String sql = "UPDATE students SET paid_fee = paid_fee + ?, due_fee = total_fee - paid_fee WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDouble(1, paid);
        ps.setInt(2, id);

        ps.executeUpdate();
        System.out.println("Fee Updated Successfully!");
    }

    // DELETE
    static void deleteStudent() throws Exception {
        Connection con = DBConnection.getConnection();

        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ps.executeUpdate();
        System.out.println("Student Deleted Successfully!");
    }
}