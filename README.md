# Time Tabulator – Smart Academic Scheduling & Live Timetable Management

**Time Tabulator** is a role-based web application built with **Java, Spring Boot, and MySQL** designed to prepare proper academic schedules and support **live timetable changes** in real time. When faculty take leave, exchange lectures, or schedule extra classes, the system updates the schedule dynamically so that **students and faculty always know how upcoming classes are affected and can prepare accordingly**.

## Tech Stack
- **Backend:** Java, Spring Boot, Maven
- **Database:** MySQL
- **Frontend:** HTML, CSS, JavaScript, Thymeleaf
- **Architecture:** Layered Architecture (Controller, Service, Repository, Entity)

## Why Time Tabulator?
- **Proper Schedule Preparation:** Creates structured, clash-free timetables across courses, branches, sections, and semesters (including Normal and Lab G1/G2 batches).
- **Live Changes & Emergency Support:** Handles faculty leaves, lecture swaps, substitutions, and extra classes without breaking the routine.
- **Student-First Benefit:** Students don't just view a static timetable—they immediately see how emergency changes affect their **upcoming lectures**, helping them prepare books, labs, or travel in advance.
- **Transparent Multi-Role Coordination:** Connects Admin/Committee, Class Counsellor (CC), Student, Faculty, HOD, HR, and Director (DR) on one platform.

## Role-Wise Workflows

### Student (Primary Beneficiary)
- Logs in to view the section timetable.
- The system first checks the **CC-verified student list (G1/G2)**. If the student exists in the list, access is granted; otherwise, access is denied.
- Views accurate section routines and receives **live updates** whenever a faculty takes leave, a lecture is swapped, or an extra class is scheduled.
- Easily identifies the **impact on upcoming classes** during emergencies and prepares accordingly.

### Class Counsellor (CC)
- A faculty member assigned to one specific section.
- Manages and verifies section students divided into **G1 and G2 groups**.
- Maintains the verified student list that controls student timetable access.

### Faculty
- Teaches across different sections and academic years.
- Views personal timetable.
- Submits leave applications to HOD.
- Requests lecture swaps or extra classes to handle schedule changes collaboratively.

### HOD (Head of Department)
- Receives faculty leave requests (**Level 1 approval**) and can Accept or Reject them.
- Views current leave status.
- Views all teachers, students, and timetables filtered by course, branch, section, and year.

### HR
- **Special Override Power:** Can directly approve a faculty leave request without waiting for HOD approval, even if it is pending at HOD.
- In normal workflow, acts as **Level 2 approver**.
- Views student lists, faculty lists, and filtered timetables (course, branch, section, year-wise).
- Read-only interface: cannot modify records; can only approve or reject leave requests.

### Director (DR)
- Final approver in the normal leave workflow (after HOD and HR).
- Views leave status, student/teacher lists, and filtered timetables.
- Read-only interface: cannot modify records; can only approve or reject leave requests.

### Admin / Timetable Committee
- Manages master data (courses, branches, subjects, time slots, faculty, sections).
- Creates timetable entries, verifies clash detection, and publishes schedules.
- Updates MySQL database and CC lists on live changes.

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/sunilkumar01-rgb/Time-Tabulator.git
   cd Time-Tabulator
