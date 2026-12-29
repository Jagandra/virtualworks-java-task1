# VirtualWorks Java Task 1 — Student Grade Manager

Simple console program in Java (ITEC 1620 style) to enter student marks, calculate totals, percentages, and grades, display the topper, and search by roll number.

## Files

* `Student.java` — stores `name`, `roll`, and 5 subject `marks`, with `total()`, `percent()`, and `grade()`.
* `GradeManagerApp.java` — validates input, prevents duplicate roll numbers, prints the table and topper, and searches by roll number.

## Compile and Run

javac *.java
java GradeManagerApp

## Sample Output

How many students? 2
Roll number: R01
Student name: Kavya
Mark 1 (0-100): 90
Mark 2 (0-100): 92
Mark 3 (0-100): 88
Mark 4 (0-100): 95
Mark 5 (0-100): 90
Roll number: R02
Student name: Arjun
Mark 1 (0-100): 75
Mark 2 (0-100): 70
Mark 3 (0-100): 80
Mark 4 (0-100): 72
Mark 5 (0-100): 78

Roll	Name	Total	Percent	Grade
R01	Kavya	455	91.0	A
R02	Arjun	375	75.0	B
Topper: Kavya (R01)

Search roll: R02
Found: Arjun - B
