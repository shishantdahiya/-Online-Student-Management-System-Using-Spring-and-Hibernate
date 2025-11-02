package com.example.controller;

import com.example.config.AppConfig;
import com.example.model.Student;
import com.example.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService service = ctx.getBean(StudentService.class);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add Student\n2. View All\n3. Pay Fee\n4. Refund Fee\n5. Delete\n6. Exit");
            System.out.print("Choose: ");
            String c = sc.nextLine();
            if (c.equals("1")) {
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.print("Fee Balance: "); double fb = Double.parseDouble(sc.nextLine());
                Student s = new Student(); s.setName(name); s.setEmail(email); s.setFeeBalance(fb);
                service.addStudent(s);
            } else if (c.equals("2")) {
                List<Student> list = service.getAllStudents();
                for (Student s : list) System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " " + s.getFeeBalance());
            } else if (c.equals("3")) {
                System.out.print("Student ID: "); int id = Integer.parseInt(sc.nextLine());
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                service.payFee(id, amt);
            } else if (c.equals("4")) {
                System.out.print("Student ID: "); int id = Integer.parseInt(sc.nextLine());
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                service.refundFee(id, amt);
            } else if (c.equals("5")) {
                System.out.print("Student ID: "); int id = Integer.parseInt(sc.nextLine());
                service.deleteStudent(id);
            } else if (c.equals("6")) break;
            else System.out.println("Invalid");
        }
        sc.close();
        ctx.close();
    }
}
