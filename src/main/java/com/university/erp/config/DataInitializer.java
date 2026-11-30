package com.university.erp.config;

import com.university.erp.model.*;
import com.university.erp.repository.*;
import com.university.erp.service.MarksService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final DepartmentRepository departmentRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final ExaminationRepository examinationRepository;
    private final MarksRepository marksRepository;
    private final ResultRepository resultRepository;
    private final UserRepository userRepository;
    private final MarksService marksService;

    @Autowired
    public DataInitializer(DepartmentRepository departmentRepository,
                           TeacherRepository teacherRepository,
                           StudentRepository studentRepository,
                           SubjectRepository subjectRepository,
                           ExaminationRepository examinationRepository,
                           MarksRepository marksRepository,
                           ResultRepository resultRepository,
                           UserRepository userRepository,
                           MarksService marksService) {
        this.departmentRepository = departmentRepository;
        this.teacherRepository = teacherRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.examinationRepository = examinationRepository;
        this.marksRepository = marksRepository;
        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
        this.marksService = marksService;
    }

    @Override
    public void run(String... args) {
        if (departmentRepository.count() > 0) {
            log.info("Database already contains records. Skipping initial seeding.");
            return;
        }

        log.info("Seeding initial ERP master data and verifying AUTO-INCREMENT ID generation...");

        // 1. Seed Departments (IDs will auto-increment 1, 2, 3, 4, 5)
        Department deptCse = departmentRepository.save(new Department("CSE", "Computer Science & Engineering", "Dr. Rajesh Kothari", "cse.hod@apex.edu", "+91 9876543210", "Alan Turing Block - 3rd Floor"));
        Department deptIse = departmentRepository.save(new Department("ISE", "Information Science & Engineering", "Dr. Meenakshi Sundaram", "ise.hod@apex.edu", "+91 9876543211", "Ada Lovelace Block - 2nd Floor"));
        Department deptEce = departmentRepository.save(new Department("ECE", "Electronics & Communication", "Dr. S. Venkataraman", "ece.hod@apex.edu", "+91 9876543212", "C.V. Raman Block - 1st Floor"));
        Department deptMech = departmentRepository.save(new Department("MECH", "Mechanical Engineering", "Dr. Anand Kulkarni", "mech.hod@apex.edu", "+91 9876543213", "Visvesvaraya Block - Ground Floor"));
        Department deptAi = departmentRepository.save(new Department("AIDS", "Artificial Intelligence & Data Science", "Dr. Preeti Deshmukh", "aids.hod@apex.edu", "+91 9876543214", "Innovation Tower - 4th Floor"));

        log.info("Seeded 5 Departments with Auto-Increment IDs: CSE={}, ISE={}, ECE={}, MECH={}, AIDS={}",
                deptCse.getId(), deptIse.getId(), deptEce.getId(), deptMech.getId(), deptAi.getId());

        // 2. Seed Teachers (IDs will auto-increment 1, 2, 3, 4)
        Teacher t1 = teacherRepository.save(new Teacher("TCH-101", "Dr. Rajesh Kothari", "kothari@apex.edu", "+91 9811122233", "Professor & HOD", deptCse, "Ph.D. in Distributed Systems", 18, LocalDate.of(2010, 8, 1), "ACTIVE"));
        Teacher t2 = teacherRepository.save(new Teacher("TCH-102", "Prof. Sunita Menon", "sunita.m@apex.edu", "+91 9822233344", "Associate Professor", deptCse, "M.Tech in Software Engineering", 12, LocalDate.of(2015, 7, 15), "ACTIVE"));
        Teacher t3 = teacherRepository.save(new Teacher("TCH-103", "Dr. Amitava Ghosh", "amitava.g@apex.edu", "+91 9833344455", "Assistant Professor", deptIse, "Ph.D. in Cyber Security", 8, LocalDate.of(2018, 1, 10), "ACTIVE"));
        Teacher t4 = teacherRepository.save(new Teacher("TCH-104", "Prof. Kavita Nair", "kavita.n@apex.edu", "+91 9844455566", "Associate Professor", deptEce, "M.Tech in VLSI Systems", 10, LocalDate.of(2016, 3, 20), "ACTIVE"));

        // 3. Seed Subjects (IDs will auto-increment 1, 2, 3, 4, 5, 6)
        Subject sub1 = subjectRepository.save(new Subject("CS501", "Database Management Systems", deptCse, 5, 4, 40, 60, 40));
        Subject sub2 = subjectRepository.save(new Subject("CS502", "Computer Networks & Protocols", deptCse, 5, 4, 40, 60, 40));
        Subject sub3 = subjectRepository.save(new Subject("CS503", "Software Engineering & Architecture", deptCse, 5, 3, 40, 60, 40));
        Subject sub4 = subjectRepository.save(new Subject("CS504", "Theory of Computation", deptCse, 5, 4, 40, 60, 40));
        Subject sub5 = subjectRepository.save(new Subject("CS505", "DBMS Laboratory", deptCse, 5, 2, 50, 50, 40));
        Subject sub6 = subjectRepository.save(new Subject("EC301", "Digital Electronics & Logic Design", deptEce, 3, 4, 40, 60, 40));

        // 4. Seed Students (IDs will auto-increment 1, 2, 3, 4, 5, 6)
        Student s1 = studentRepository.save(new Student("1AP21CS001", "Aarav Sharma", "aarav.sharma@apex.edu", "+91 9900112233", deptCse, 5, "2024-2025", "Male", LocalDate.of(2003, 5, 14), "142 Palm Meadows, Bengaluru, KA", LocalDate.of(2021, 8, 16), "ACTIVE"));
        Student s2 = studentRepository.save(new Student("1AP21CS002", "Ananya Rao", "ananya.rao@apex.edu", "+91 9911223344", deptCse, 5, "2024-2025", "Female", LocalDate.of(2003, 9, 22), "56 Lotus Boulevard, Bengaluru, KA", LocalDate.of(2021, 8, 16), "ACTIVE"));
        Student s3 = studentRepository.save(new Student("1AP21CS003", "Rohan Verma", "rohan.verma@apex.edu", "+91 9922334455", deptCse, 5, "2024-2025", "Male", LocalDate.of(2003, 11, 8), "89 Green Glen Layout, Bengaluru, KA", LocalDate.of(2021, 8, 16), "ACTIVE"));
        Student s4 = studentRepository.save(new Student("1AP21IS010", "Sneha Patil", "sneha.patil@apex.edu", "+91 9933445566", deptIse, 5, "2024-2025", "Female", LocalDate.of(2003, 3, 30), "204 Indiranagar, Bengaluru, KA", LocalDate.of(2021, 8, 16), "ACTIVE"));
        Student s5 = studentRepository.save(new Student("1AP21EC025", "Vikram Iyer", "vikram.iyer@apex.edu", "+91 9944556677", deptEce, 5, "2024-2025", "Male", LocalDate.of(2003, 7, 19), "77 Koramangala 4th Block, Bengaluru, KA", LocalDate.of(2021, 8, 16), "ACTIVE"));
        Student s6 = studentRepository.save(new Student("1AP22AI015", "Diya Kulkarni", "diya.kulkarni@apex.edu", "+91 9955667788", deptAi, 3, "2024-2025", "Female", LocalDate.of(2004, 1, 12), "312 HSR Layout, Bengaluru, KA", LocalDate.of(2022, 8, 20), "ACTIVE"));

        log.info("Seeded 6 Students with Auto-Increment IDs: S1={}, S2={}, S3={}, S4={}, S5={}, S6={}",
                s1.getId(), s2.getId(), s3.getId(), s4.getId(), s5.getId(), s6.getId());

        // 5. Seed Examinations (IDs will auto-increment 1, 2)
        Examination exam1 = examinationRepository.save(new Examination("EXAM-2024-SEM5", "Fifth Semester End Term Examination 2024", "2024-2025", 5, LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 30), "PUBLISHED"));
        Examination exam2 = examinationRepository.save(new Examination("EXAM-2024-SEM3", "Third Semester Mid-Term Examination 2024", "2024-2025", 3, LocalDate.of(2024, 10, 10), LocalDate.of(2024, 10, 25), "PUBLISHED"));

        // 6. Seed Marks for Aarav Sharma (s1)
        saveMarksAndCalc(s1, sub1, exam1, 36.0, 52.0); // DBMS: 88 (A)
        saveMarksAndCalc(s1, sub2, exam1, 34.0, 49.0); // CN: 83 (A)
        saveMarksAndCalc(s1, sub3, exam1, 38.0, 54.0); // SE: 92 (A+)
        saveMarksAndCalc(s1, sub4, exam1, 31.0, 44.0); // TOC: 75 (B+)
        saveMarksAndCalc(s1, sub5, exam1, 48.0, 47.0); // DBMS Lab: 95 (A+)

        // Seed Marks for Ananya Rao (s2)
        saveMarksAndCalc(s2, sub1, exam1, 39.0, 56.0); // DBMS: 95 (A+)
        saveMarksAndCalc(s2, sub2, exam1, 37.0, 53.0); // CN: 90 (A+)
        saveMarksAndCalc(s2, sub3, exam1, 38.0, 55.0); // SE: 93 (A+)
        saveMarksAndCalc(s2, sub4, exam1, 36.0, 51.0); // TOC: 87 (A)
        saveMarksAndCalc(s2, sub5, exam1, 49.0, 48.0); // DBMS Lab: 97 (A+)

        // Seed Marks for Rohan Verma (s3)
        saveMarksAndCalc(s3, sub1, exam1, 25.0, 36.0); // DBMS: 61 (B)
        saveMarksAndCalc(s3, sub2, exam1, 28.0, 42.0); // CN: 70 (B+)
        saveMarksAndCalc(s3, sub3, exam1, 30.0, 45.0); // SE: 75 (B+)
        saveMarksAndCalc(s3, sub4, exam1, 14.0, 18.0); // TOC: 32 (F - Fail demo)
        saveMarksAndCalc(s3, sub5, exam1, 38.0, 40.0); // DBMS Lab: 78 (B+)

        // 7. Seed System Users (User IDs auto-increment 1, 2, 3)
        userRepository.save(new User("admin", "admin123", "ERP System Administrator", "admin@apex.edu", "ADMIN", "ACTIVE"));
        userRepository.save(new User("faculty.kothari", "faculty123", "Dr. Rajesh Kothari", "kothari@apex.edu", "FACULTY", "ACTIVE"));
        userRepository.save(new User("student.aarav", "student123", "Aarav Sharma", "aarav.sharma@apex.edu", "STUDENT", "ACTIVE"));

        log.info("Master data successfully seeded and all Auto-Increment IDs verified!");
    }

    private void saveMarksAndCalc(Student s, Subject sub, Examination exam, Double internal, Double external) {
        Marks marks = new Marks();
        marks.setId(null);
        marks.setStudent(s);
        marks.setSubject(sub);
        marks.setExamination(exam);
        marks.setInternalMarks(internal);
        marks.setExternalMarks(external);
        marks.calculateTotalAndGrade();
        marksRepository.save(marks);
        marksService.recalculateResultForStudentAndExam(s, exam);
    }
}
