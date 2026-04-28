package com.fasthostel.ui;

import com.fasthostel.dao.BookingDAO;
import com.fasthostel.dao.ComplaintDAO;
import com.fasthostel.dao.RoomDAO;
import com.fasthostel.dao.StudentDAO;
import com.fasthostel.models.Booking;
import com.fasthostel.models.Complaint;
import com.fasthostel.models.Room;
import com.fasthostel.models.Student;

import java.util.List;
import java.util.Scanner;

public class AdminMenu {
    private Scanner scanner;
    private StudentDAO studentDAO;
    private RoomDAO roomDAO;
    private BookingDAO bookingDAO;
    private ComplaintDAO complaintDAO;

    public AdminMenu(Scanner scanner) {
        this.scanner      = scanner;
        this.studentDAO   = new StudentDAO();
        this.roomDAO      = new RoomDAO();
        this.bookingDAO   = new BookingDAO();
        this.complaintDAO = new ComplaintDAO();
    }

    public void show() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║         ADMIN DASHBOARD              ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. View All Students                ║");
            System.out.println("║  2. View All Rooms                   ║");
            System.out.println("║  3. Add New Room                     ║");
            System.out.println("║  4. View All Bookings                ║");
            System.out.println("║  5. Approve/Reject Booking           ║");
            System.out.println("║  6. View All Complaints              ║");
            System.out.println("║  7. Resolve Complaint                ║");
            System.out.println("║  8. Delete Student                   ║");
            System.out.println("║  9. Logout                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: viewAllStudents(); break;
                case 2: viewAllRooms(); break;
                case 3: addRoom(); break;
                case 4: viewAllBookings(); break;
                case 5: updateBookingStatus(); break;
                case 6: viewAllComplaints(); break;
                case 7: resolveComplaint(); break;
                case 8: deleteStudent(); break;
                case 9:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void viewAllStudents() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║           ALL STUDENTS               ║");
        System.out.println("╚══════════════════════════════════════╝");
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered.");
        } else {
            for (Student s : students) System.out.println(s);
        }
    }

    private void viewAllRooms() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║             ALL ROOMS                ║");
        System.out.println("╚══════════════════════════════════════╝");
        List<Room> rooms = roomDAO.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
        } else {
            for (Room r : rooms) System.out.println(r);
        }
    }

    private void addRoom() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║            ADD NEW ROOM              ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Room Number: ");
        String roomNumber = scanner.nextLine();
        System.out.print("Room Type (Single/Double/Triple): ");
        String roomType = scanner.nextLine();
        System.out.print("Capacity: ");
        int capacity = scanner.nextInt();
        System.out.print("Fee Per Month: ");
        double fee = scanner.nextDouble();
        scanner.nextLine();

        Room room = new Room();
        room.setRoomNumber(roomNumber);
        room.setRoomType(roomType);
        room.setCapacity(capacity);
        room.setFeePerMonth(fee);
        room.setStatus("Available");

        if (roomDAO.addRoom(room)) {
            System.out.println("✅ Room added successfully!");
        } else {
            System.out.println("❌ Failed to add room.");
        }
    }

    private void viewAllBookings() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║           ALL BOOKINGS               ║");
        System.out.println("╚══════════════════════════════════════╝");
        List<Booking> bookings = bookingDAO.getAllBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            for (Booking b : bookings) System.out.println(b);
        }
    }

    private void updateBookingStatus() {
        viewAllBookings();
        System.out.print("\nEnter Booking ID: ");
        int bookingId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Status (Approved/Rejected): ");
        String status = scanner.nextLine();

        if (bookingDAO.updateBookingStatus(bookingId, status)) {
            System.out.println("✅ Booking status updated!");
        } else {
            System.out.println("❌ Failed to update booking.");
        }
    }

    private void viewAllComplaints() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║          ALL COMPLAINTS              ║");
        System.out.println("╚══════════════════════════════════════╝");
        List<Complaint> complaints = complaintDAO.getAllComplaints();
        if (complaints.isEmpty()) {
            System.out.println("No complaints found.");
        } else {
            for (Complaint c : complaints) System.out.println(c);
        }
    }

    private void resolveComplaint() {
        viewAllComplaints();
        System.out.print("\nEnter Complaint ID to resolve: ");
        int complaintId = scanner.nextInt();
        scanner.nextLine();

        if (complaintDAO.updateComplaintStatus(complaintId, "Resolved")) {
            System.out.println("✅ Complaint resolved!");
        } else {
            System.out.println("❌ Failed to resolve complaint.");
        }
    }

    private void deleteStudent() {
        viewAllStudents();
        System.out.print("\nEnter Student ID to delete: ");
        int studentId = scanner.nextInt();
        scanner.nextLine();

        if (studentDAO.deleteStudent(studentId)) {
            System.out.println("✅ Student deleted successfully!");
        } else {
            System.out.println("❌ Failed to delete student.");
        }
    }
}