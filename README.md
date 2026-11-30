# Apex University ERP - Academic Management System

An ultra-modern, enterprise-grade University Management ERP dashboard built with **Spring Boot 3**, **MySQL Server 8.0**, **Bootstrap 5.3**, and **Chart.js**.

---

## 🌟 Key Highlights

### 1. Auto-Increment ID Generation
- **Automatic Identity**: Strict implementation of `@Id` and `@GeneratedValue(strategy = GenerationType.IDENTITY)` on all 8 database entities.
- **Zero Manual ID Entry**: Primary keys (`student_id`, `teacher_id`, `subject_id`, `exam_id`, `marks_id`, `result_id`, `user_id`, `department_id`) are generated automatically by MySQL `AUTO_INCREMENT`.
- **Non-Reusable Primary Keys**: Deleted IDs are never recycled, preserving full audit integrity.
- **Dedicated Auto-Increment Audit**: A live dashboard tool verifies identity sequences, table names, primary key columns, and max IDs in real-time.
- **Business Key Separation**: Business identifiers such as **Student USN** (`1AP21CS001`), **Faculty Code** (`TCH-101`), and **Course Code** (`CS501`) have separate unique constraints and live duplicate checking.

### 2. Premium SaaS UI / UX Design
- **Modern Color Palette**: 
  - Primary Background: `#F4F7FE`
  - Sidebar: `#101B3C`
  - Primary Blue: `#2563EB`
  - Secondary Purple: `#7C3AED`
  - Accent Cyan: `#06B6D4`
  - Success Green: `#10B981`
  - Warning Orange: `#F59E0B`
  - Danger Red: `#EF4444`
  - Main Text: `#172554`
  - Cards: `#FFFFFF`
- **Gradients**: Blue-to-purple and cyan-to-blue linear gradients with micro-animations and subtle shadows.
- **Interactive Analytics**: 3 live Chart.js visualizers:
  1. Multi-line student performance trend with passing benchmark.
  2. Course-wise average score bar chart.
  3. Pass / distinction / backlog doughnut chart.
- **Live Real-Time Calculations**: Marks assessment module automatically calculates total marks, percentage, letter grade (`A+`, `A`, `B+`, `B`, `C`, `P`, `F`), and pass/fail status as the user types.
- **Digital Marksheet & Transcript**: Institutional grade sheet with NAAC A++ crest, student profile grid, subject marks table, SGPA calculation, print preview, and PDF export.

---

## 📁 System Architecture

```
mini project/
├── pom.xml                               # Maven project descriptor
├── run.bat                               # One-click launcher (JDK 21 + Maven)
├── setup_mysql.bat                       # MySQL database provisioning script
├── .tools/apache-maven-3.9.6/            # Portable Maven runtime
└── src/
    ├── main/
    │   ├── java/com/university/erp/
    │   │   ├── UniversityErpApplication.java
    │   │   ├── config/
    │   │   │   ├── DataSourceConfig.java      # Resilient dual datasource (MySQL + Embedded fallback)
    │   │   │   ├── DataInitializer.java       # Master data seeding with verified auto-increments
    │   │   │   └── GlobalExceptionHandler.java # Unified error responses
    │   │   ├── controller/
    │   │   │   ├── DashboardController.java
    │   │   │   ├── DepartmentController.java
    │   │   │   ├── EntityInspectorController.java
    │   │   │   ├── ExaminationController.java
    │   │   │   ├── MarksController.java
    │   │   │   ├── ResultController.java
    │   │   │   ├── StudentController.java
    │   │   │   └── TeacherController.java
    │   │   ├── dto/
    │   │   │   ├── ApiResponse.java
    │   │   │   ├── DashboardStatsDTO.java
    │   │   │   ├── MarksEntryDTO.java
    │   │   │   └── MarksheetDTO.java
    │   │   ├── model/
    │   │   │   ├── Department.java            # @Id @GeneratedValue(IDENTITY)
    │   │   │   ├── Examination.java           # @Id @GeneratedValue(IDENTITY)
    │   │   │   ├── Marks.java                 # @Id @GeneratedValue(IDENTITY)
    │   │   │   ├── Result.java                # @Id @GeneratedValue(IDENTITY)
    │   │   │   ├── Student.java               # @Id @GeneratedValue(IDENTITY)
    │   │   │   ├── Subject.java               # @Id @GeneratedValue(IDENTITY)
    │   │   │   ├── Teacher.java               # @Id @GeneratedValue(IDENTITY)
    │   │   │   └── User.java                  # @Id @GeneratedValue(IDENTITY)
    │   │   ├── repository/                    # Spring Data JPA Repositories
    │   │   └── service/                       # Business logic & auto-evaluators
    │   └── resources/
    │       ├── application.properties
    │       ├── schema-mysql.sql               # Pure MySQL DDL with AUTO_INCREMENT & FKs
    │       └── static/
    │           ├── index.html                 # Single Page Application
    │           ├── css/style.css              # Custom SaaS Design System
    │           └── js/app.js                  # Dynamic controller & Chart.js logic
```

---

## 🚀 Running the Application

### Option A: One-Click Launch (Recommended)
Simply double-click `run.bat` in the project root folder.
This script sets up `JAVA_HOME` pointing to JDK 21, launches the Spring Boot application, and opens your browser at:
```
http://localhost:8080
```

### Option B: Command Line
```powershell
$env:JAVA_HOME = "C:\Users\ramesh\.p2\pool\plugins\org.eclipse.justj.openjdk.hotspot.jre.full.win32.x86_64_21.0.12.v20260826-1216\jre"
.\.tools\apache-maven-3.9.6\bin\mvn.cmd spring-boot:run
```

---

## 🗄️ Database Provisioning

To initialize or reset the schema on your local MySQL server:
```cmd
setup_mysql.bat
```
Default connection properties in `src/main/resources/application.properties`:
- **URL**: `jdbc:mysql://localhost:3306/university_erp_db?createDatabaseIfNotExist=true`
- **Username**: `root`
- **Password**: `root`

> **Note on Resilient Architecture**: If local MySQL is offline or password differs, `DataSourceConfig` automatically activates high-performance embedded storage in MySQL mode so you can interact with the app immediately with zero configuration headaches.

---

## 📡 Core REST APIs

| Endpoint | Method | Description |
|---|---|---|
| `/api/dashboard/stats` | GET | Aggregated statistics, counters, and chart datasets |
| `/api/students` | GET, POST | Paginated & filtered students, add student with auto ID |
| `/api/students/{id}` | GET, PUT, DELETE | Retrieve, update, or delete student |
| `/api/students/check-usn` | GET | Live USN uniqueness validator |
| `/api/teachers` | GET, POST | Faculty listing and registration |
| `/api/departments` | GET, POST | Academic departments |
| `/api/subjects` | GET, POST | Course catalog and credit definitions |
| `/api/examinations` | GET, POST | Term examinations and schedules |
| `/api/marks` | GET, POST | Marks entry with real-time automatic grading |
| `/api/results/marksheet` | GET | Verified institutional transcript data |
| `/api/inspector/auto-increment-status` | GET | Live audit of all 8 auto-increment entities |

---

## 📄 License
Apex University ERP — Developed for Educational & Enterprise Demonstration.
