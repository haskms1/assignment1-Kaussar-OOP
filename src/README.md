# Assignment 1 - Object-Oriented-Programming
## A) Project Overview
````
This project is simple and small Java program. It includes 3 classes:
1. Student - Stores information of students.
2. Course - stores the course information and an array fo students.
3. Main - main program that tests other two classes.
````
````
The purpose of the program is to practice OOP. In this project i used topics that we learned in Practice 
and Lecture classes:
- Data types: String, Int, Double, Boolean.
- Conditions and Loop: If, Else-If, For.
- Arrays: I used in Main, Student, Course.
- Composition: Course has an array of Student objects inside it.
````
## B) Class Descriptions

### Student class:
````
1) I used fields like name, id, major, gpa, credits and there are all private.
2) Constructor: Student(name, id, major). It sets gpa to 0.0 and credits to 0.
3) Methods: 
- Getter/Setter - read and change each field/check new value.
- addCredits(int c) - adds credit c to student.
- updateGPA(double newGPA) - update a new GPA.
- isHonors() - returns TRUE if GPA >= 3.5.
- toString() - return student information a  as text.
````
### Course class:
````
1) Fields: courseName, instructor, students[]. All private.
2) Constructor: Course(courseName, instructoe, size). Size is limit of students we give.
3) Methods: 
- addStudent(Student s, int index) - puts student in the array.
- courseAverageGPA() - calculates the average GPA of the students.
- highestCreditStudent() - Find the student with high credit.
- toString() - returns summary of the course.
````
### Main class:
````
   - getTopStudent(Student[] arr) - find the students with the highest gpa.
   - countHonors(Students[] arr) - count students honors.
   - totalCredits(Student[] arr) - summarize the credits of all the students.
````
## C) Instructions to Compile and Run
````
javac *.java
java Main
````
## D) Screenshots

![Output](C:\Users\Kausar\IdeaProjects\Assignment1 M.Kaussar\docs\screenshots\D-class.png)

## E) Reflection Section
``````
I learned how to built a program using classes and objects. Also, i learned how to use one class into
another class. The most challenge part for me was working with arrays(null, must to check...) and some
-times syntax ERROR.
