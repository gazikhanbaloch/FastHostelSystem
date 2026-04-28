package com.fasthostel.ui;

import com.fasthostel.dao.StudentDAO;
import com.fasthostel.models.Admin;
import com.fasthostel.models.Student;
import com.fasthostel.utils.DatabaseConnection;

import java.sql.*;
import java.util.Scanner;

public class MainMenu {
    private Scanner scanner;
    private StudentDAO studentDAO;

    public MainMenu() {
        this.scanner    = new Scanner(System.in);
        this.studentDAO = new StudentDAO();
    }

    public void show() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   FAST HOSTEL RESERVATION SYSTEM    ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Student Login                    ║");
            System.out.println("║  2. Student Register                 ║");
            System.out.println("║  3. Admin Login                      ║");
            System.out.println("║  4. Exit                             ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: studentLogin(); break;
                case 2: studentRegister(); break;
                case 3: adminLogin(); break;
                case 4:
                    System.out.println("\n👋 Thank you for using FAST Hostel System!");
                    DatabaseConnection.closeConnection();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void studentLogin() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║          STUDENT LOGIN               ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        Student student = studentDAO.loginStudent(roll, password);
        if (student != null) {
            System.out.println("✅ Login successful! Welcome " + student.getName());
            new StudentMenu(student, scanner).show();
        } else {
            System.out.println("❌ Invalid credentials!");
        }
    }

    private void studentRegister() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║        STUDENT REGISTRATION          ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Roll Number: ");
        String roll = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Department (CS/SE/EE/ME): ");
        String dept = scanner.nextLine();
        System.out.print("Semester: ");
        int semester = scanner.nextInt();
        scanner.nextLine();

        Student student = new Student();
        student.setName(name);
        student.setRollNumber(roll);
        student.setEmail(email);
        student.setPhone(phone);
        student.setPassword(password);
        student.setDepartment(dept);
        student.setSemester(semester);

        if (studentDAO.registerStudent(student)) {
            System.out.println("✅ Registration successful! Please login.");
        } else {
            System.out.println("❌ Registration failed. Roll number or email may already exist.");
        }
    }

    private void adminLogin() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║           ADMIN LOGIN                ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Admin admin = new Admin(
                        rs.getInt("admin_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("name")
                );
                System.out.println("✅ Admin login successful! Welcome " + admin.getName());
                new AdminMenu(scanner).show();
            } else {
                System.out.println("❌ Invalid admin credentials!");
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}