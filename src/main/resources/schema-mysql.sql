-- ===================================================================
-- APEX UNIVERSITY ERP - COMPLETE MYSQL DATABASE SCHEMA
-- Features:
-- 1. Explicit AUTO_INCREMENT on ALL Primary Keys
-- 2. Clean Foreign Key Relationships with Referential Integrity
-- 3. Business Key Unique Constraints (USN, Employee Code, Course Code)
-- 4. InnoDB Storage Engine with UTF8MB4 Collation
-- ===================================================================

CREATE DATABASE IF NOT EXISTS `university_erp_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `university_erp_db`;

-- 1. Departments Table
CREATE TABLE IF NOT EXISTS `departments` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `department_code` VARCHAR(20) NOT NULL UNIQUE,
    `name` VARCHAR(150) NOT NULL,
    `hod_name` VARCHAR(100),
    `email` VARCHAR(100),
    `phone` VARCHAR(20),
    `building` VARCHAR(100),
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- 2. Teachers Table
CREATE TABLE IF NOT EXISTS `teachers` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `employee_code` VARCHAR(30) NOT NULL UNIQUE,
    `full_name` VARCHAR(100) NOT NULL,
    `email` VARCHAR(100) NOT NULL UNIQUE,
    `phone` VARCHAR(20) NOT NULL,
    `designation` VARCHAR(50) NOT NULL,
    `department_id` BIGINT NOT NULL,
    `qualification` VARCHAR(100),
    `experience_years` INT DEFAULT 0,
    `joining_date` DATE,
    `status` VARCHAR(20) DEFAULT 'ACTIVE',
    PRIMARY KEY (`id`),
    CONSTRAINT `fk_teacher_department` FOREIGN KEY (`department_id`) REFERENCES `departments` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- 3. Students Table
CREATE TABLE IF NOT EXISTS `students` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `usn` VARCHAR(30) NOT NULL UNIQUE,
    `full_name` VARCHAR(100) NOT NULL,
    `email` VARCHAR(100) NOT NULL UNIQUE,
    `phone` VARCHAR(20) NOT NULL,
    `department_id` BIGINT NOT NULL,
    `semester` INT NOT NULL,
    `academic_year` VARCHAR(20) NOT NULL,
    `gender` VARCHAR(20),
    `date_of_birth` DATE,
    `address` TEXT,
    `enrollment_date` DATE,
    `status` VARCHAR(20) DEFAULT 'ACTIVE',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    CONSTRAINT `fk_student_department` FOREIGN KEY (`department_id`) REFERENCES `departments` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- 4. Subjects Table
CREATE TABLE IF NOT EXISTS `subjects` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `subject_code` VARCHAR(20) NOT NULL UNIQUE,
    `subject_name` VARCHAR(150) NOT NULL,
    `department_id` BIGINT NOT NULL,
    `semester` INT NOT NULL,
    `credits` INT NOT NULL DEFAULT 4,
    `max_internal_marks` INT NOT NULL DEFAULT 40,
    `max_external_marks` INT NOT NULL DEFAULT 60,
    `passing_marks` INT NOT NULL DEFAULT 40,
    PRIMARY KEY (`id`),
    CONSTRAINT `fk_subject_department` FOREIGN KEY (`department_id`) REFERENCES `departments` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- 5. Examinations Table
CREATE TABLE IF NOT EXISTS `examinations` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `exam_code` VARCHAR(30) NOT NULL UNIQUE,
    `exam_name` VARCHAR(150) NOT NULL,
    `academic_year` VARCHAR(20) NOT NULL,
    `semester` INT NOT NULL,
    `start_date` DATE NOT NULL,
    `end_date` DATE NOT NULL,
    `status` VARCHAR(20) DEFAULT 'UPCOMING',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- 6. Marks Table
CREATE TABLE IF NOT EXISTS `marks` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `student_id` BIGINT NOT NULL,
    `subject_id` BIGINT NOT NULL,
    `examination_id` BIGINT NOT NULL,
    `internal_marks` DOUBLE NOT NULL DEFAULT 0.0,
    `external_marks` DOUBLE NOT NULL DEFAULT 0.0,
    `total_marks` DOUBLE NOT NULL DEFAULT 0.0,
    `percentage` DOUBLE NOT NULL DEFAULT 0.0,
    `grade` VARCHAR(10) NOT NULL,
    `status` VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_student_subject_exam` (`student_id`, `subject_id`, `examination_id`),
    CONSTRAINT `fk_marks_student` FOREIGN KEY (`student_id`) REFERENCES `students` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT `fk_marks_subject` FOREIGN KEY (`subject_id`) REFERENCES `subjects` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT `fk_marks_exam` FOREIGN KEY (`examination_id`) REFERENCES `examinations` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- 7. Results Table
CREATE TABLE IF NOT EXISTS `results` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `student_id` BIGINT NOT NULL,
    `examination_id` BIGINT NOT NULL,
    `total_marks_obtained` DOUBLE NOT NULL DEFAULT 0.0,
    `total_max_marks` DOUBLE NOT NULL DEFAULT 0.0,
    `overall_percentage` DOUBLE NOT NULL DEFAULT 0.0,
    `overall_grade` VARCHAR(10) NOT NULL,
    `result_status` VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    `cgpa` DOUBLE NOT NULL DEFAULT 0.0,
    `declaration_date` DATE,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_result_student_exam` (`student_id`, `examination_id`),
    CONSTRAINT `fk_result_student` FOREIGN KEY (`student_id`) REFERENCES `students` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT `fk_result_exam` FOREIGN KEY (`examination_id`) REFERENCES `examinations` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- 8. Users Table
CREATE TABLE IF NOT EXISTS `erp_users` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    `full_name` VARCHAR(100) NOT NULL,
    `email` VARCHAR(100) NOT NULL UNIQUE,
    `role` VARCHAR(20) NOT NULL DEFAULT 'ADMIN',
    `status` VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;
