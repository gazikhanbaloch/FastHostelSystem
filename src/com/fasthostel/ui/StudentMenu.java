package com.fasthostel.ui;

import com.fasthostel.dao.BookingDAO;
import com.fasthostel.dao.ComplaintDAO;
import com.fasthostel.dao.RoomDAO;
import com.fasthostel.models.Booking;
import com.fasthostel.models.Complaint;
import com.fasthostel.models.Room;
import com.fasthostel.models.Student;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class StudentMenu {
    private Student student;
    private Scanner scanner;
    private RoomDAO roomDAO;
    private BookingDAO bookingDAO;
    private ComplaintDAO complaintDAO;

    public StudentMenu(Student student, Scanner scanner) {
        this.student      = student;
        this.scanner      = scanner;
        this.roomDAO      = new RoomDAO();
        this.bookingDAO   = new BookingDAO();
        this.complaintDAO = new ComplaintDAO();
    }

    public void show() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║       STUDENT DASHBOARD              ║");
            System.out.println("║  Welcome, " + student.getName() + "!");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. View Available Rooms             ║");
            System.out.println("║  2. Book a Room                      ║");
            System.out.println("║  3. View My Bookings                 ║");
            System.out.println("║  4. Submit Complaint                 ║");
            System.out.println("║  5. View My Complaints               ║");
            System.out.println("║  6. Logout                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: viewAvailableRooms(); break;
                case 2: bookRoom(); break;
                case 3: viewMyBookings(); break;
                case 4: submitComplaint(); break;
                case 5: viewMyComplaints(); break;
                case 6:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void viewAvailableRooms() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║         AVAILABLE ROOMS              ║");
        System.out.println("╚══════════════════════════════════════╝");
        List<Room> rooms = roomDAO.getAvailableRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms available at the moment.");
        } else {
            for (Room r : rooms) {
                System.out.println(r);
            }
        }
    }

    private void bookRoom() {
        viewAvailableRooms();
        System.out.print("\nEnter Room ID to book: ");
        int roomId = scanner.nextInt();
        scanner.nextLine();

        Room room = roomDAO.getRoomById(roomId);
        if (room == null) {
            System.out.println("Room not found!");
            return;
        }
        if (!room.getStatus().equals("Available")) {
            System.out.println("Room is not available!");
            return;
        }

        System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
        String checkIn = scanner.nextLine();
        System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
        String checkOut = scanner.nextLine();

        Booking booking = new Booking();
        booking.setStudentId(student.getStudentId());
        booking.setRoomId(roomId);
        booking.setBookingDate(new Date(System.currentTimeMillis()));
        booking.setCheckIn(Date.valueOf(checkIn));
        booking.setCheckOut(Date.valueOf(checkOut));
        booking.setStatus("Pending");

        if (bookingDAO.addBooking(booking)) {
            System.out.println("✅ Room booked successfully! Waiting for admin approval.");
        } else {
            System.out.println("❌ Booking failed. Try again.");
        }
    }

    private void viewMyBookings() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║           MY BOOKINGS                ║");
        System.out.println("╚══════════════════════════════════════╝");
        List<Booking> bookings = bookingDAO.getBookingsByStudent(student.getStudentId());
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }

    private void submitComplaint() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║         SUBMIT COMPLAINT             ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Enter Complaint Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        Complaint complaint = new Complaint();
        complaint.setStudentId(student.getStudentId());
        complaint.setTitle(title);
        complaint.setDescription(description);
        complaint.setStatus("Pending");
        complaint.setSubmittedDate(new Date(System.currentTimeMillis()));

        if (complaintDAO.addComplaint(complaint)) {
            System.out.println("✅ Complaint submitted successfully!");
        } else {
            System.out.println("❌ Failed to submit complaint.");
        }
    }

    private void viewMyComplaints() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║          MY COMPLAINTS               ║");
        System.out.println("╚══════════════════════════════════════╝");
        List<Complaint> complaints = complaintDAO.getComplaintsByStudent(student.getStudentId());
        if (complaints.isEmpty()) {
            System.out.println("No complaints found.");
        } else {
            for (Complaint c : complaints) {
                System.out.println(c);
            }
        }
    }
}