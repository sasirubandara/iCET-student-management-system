# iCET Student Management System (Java CLI)

[![Java CI](https://github.com/sasirubandara/iCET-student-management-system/actions/workflows/java-ci.yml/badge.svg?branch=main)](https://github.com/sasirubandara/iCET-student-management-system/actions/workflows/java-ci.yml)
[![Latest release](https://img.shields.io/github/v/release/sasirubandara/iCET-student-management-system?label=release)](https://github.com/sasirubandara/iCET-student-management-system/releases/latest)

Register students, enter marks and check who qualifies for industry training. This Java console application calculates GPAs from two subjects and uses bubble sort to list students alphabetically without rearranging their records.

I built it for my **Programming Fundamentals (PRF) final coursework** at the Institute of Computer Engineering Technology (iCET).

[Try the demo](#try-the-demo) · [Run from source](#run-from-source) · [How the algorithms work](#how-it-works)

**[Download the executable JAR (v1.0.0)](https://github.com/sasirubandara/iCET-student-management-system/releases/download/v1.0.0/icet-student-management-system-1.0.0.jar)** · [Release notes](https://github.com/sasirubandara/iCET-student-management-system/releases/tag/v1.0.0) · [SHA-256 checksum](https://github.com/sasirubandara/iCET-student-management-system/releases/download/v1.0.0/icet-student-management-system-1.0.0.jar.sha256)

With Java 21 or later installed, open a terminal in the download folder and run

```sh
java -jar icet-student-management-system-1.0.0.jar
```

The program starts with **150 demo students across six batches**. It uses only the Java standard library and stores records in memory. Restarting the program resets all changes.

## Console preview

**Student profile** · Demo student `PR24105001` earned a GPA of 3.50. [Follow this student through the demo](#try-the-demo).

![Student profile showing PRF marks of 85, DBMS marks of 66 and a GPA of 3.5](docs/images/student-profile.svg)

## Run from source

With Git and JDK 21 installed, run these commands in a terminal.

```sh
git clone https://github.com/sasirubandara/iCET-student-management-system.git
cd iCET-student-management-system
java src/StudentManagementSystem.java
```

## Try the demo

Follow one student from their profile to the industry training report. Press Enter after each input.

| Step | Input | Expected result |
| --- | --- | --- |
| Open Student Management → View Student Profile | `1` → `3` | The program asks for a registration number. |
| Find the student | `PR24105001` | Demo Student AA has a GPA of 3.5. |
| Return home and open Report Generator → Industry Training Eligibility Report | `N` → `4` → `3` | The same student appears in the first row. |
| Return home and exit | `Y` → `5` | The program closes. |

**Why does this student qualify?** The program converts each mark to grade points before averaging. A PRF mark of 85 gives 4.00 points, and a DBMS mark of 66 gives 3.00. The resulting GPA of **3.50** exceeds 3.25, and both marks exceed 50. All three conditions must hold.

**Industry training eligibility** · Find `PR24105001` in the first row of the report.

![Training eligibility report with PR24105001 in the first row and a GPA of 3.50](docs/images/training-report.svg)

*Both previews use program output with color added for readability. Student names and national identity card numbers are placeholders.*

## Main menu

| Option | What you can do |
| --- | --- |
| 1 · Student Management | Register students, look up profiles, update details and delete records. |
| 2 · Batch Management | Create batches, open or close enrollment and check student counts. |
| 3 · Grade Management | Update marks for Programming Fundamentals (PRF) and Database Management Systems (DBMS). |
| 4 · Report Generator | List students alphabetically, filter by batch or identify students eligible for industry training. |

## How it works

The [Java source](src/StudentManagementSystem.java) demonstrates three ways to manage related records using arrays and methods.

- **Registration numbers.** `loadLastStudentNumbers()` finds the highest existing sequence number in each batch. `generateRegistrationNo()` uses the next number with a `PR` prefix for physical lectures or `OR` for online lectures. Both modes share the batch sequence.
- **Record consistency.** Five parallel arrays hold registration numbers, identity numbers, names and two sets of marks. Adding or removing a student resizes all five together so each index continues to identify one student.
- **Alphabetical reporting.** `alphabeticalOrder()` uses bubble sort on an array of indices. It compares names without regard to case and swaps indices, leaving the underlying records in their original order. For 150 students, the nested loops make 11,175 comparisons.

## Related project

My [full-stack Student Management System](https://github.com/sasirubandara/student-management-system) is a separate personal project built with Laravel and MySQL.
