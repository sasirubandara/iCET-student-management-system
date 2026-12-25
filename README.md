# iCET Student Management System

Java command-line application built for my **Programming Fundamentals (PRF) final coursework** at the Institute of Computer Engineering Technology (iCET).

The program follows a student from batch enrollment through grade entry and industry training eligibility. It runs in a terminal using only the Java standard library.

## Run locally

From the repository root with JDK 21 installed, run

```sh
java src/StudentManagementSystem.java
```

For a quick demo, select **4 → 1** to view the registration report. Enter **Y** to return home and **5** to exit.

## Features

| Menu | What you can do |
| --- | --- |
| Student Management | Register, find, edit and delete student profiles. Generate sequential registration numbers for physical and online students. |
| Batch Management | Create batches, open or close enrollment and check student counts. |
| Grade Management | Record PRF and DBMS marks and calculate GPA. |
| Report Generator | List students alphabetically, filter by batch or check industry training eligibility. |

Industry training eligibility requires a GPA above 3.25 and marks above 50 in each module.

## How the reports work

Each student occupies the same index across parallel arrays for registration numbers, NICs, names and marks. For the alphabetical report, `alphabeticalOrder()` sorts an array of indices. The report reads each student's details through those indices, keeping names and grades paired without changing the original record order.

## Demo data

The application starts with 150 records across six batches. This copy uses placeholder names and NIC numbers. Data lives in memory, so restarting the program resets all changes.

## Related project

My [full-stack Student Management System](https://github.com/sasirubandara/student-management-system) is a separate personal project built with Laravel and MySQL.
