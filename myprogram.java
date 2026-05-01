package pratice;

import java.util.*;

public class practicee {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        if(n >= 0)
            System.out.println("positive");
        else
            System.out.println("negative");
        
        if(n % 2 == 0)
            System.out.println("even");
        else
            System.out.println("odd");
    }
}




2nd pf task

import java.util.Scanner;

/**
 *
 * @author ftc
 */
public class practicee {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter Principal (P): ");
        double P = sc.nextDouble();

        System.out.print("Enter Rate (R): ");
        double R = sc.nextDouble();

        System.out.print("Enter Time (T): ");
        double T = sc.nextDouble();

        // Calculation
        double SI = (P * R * T) / 100;

        // Output
        System.out.println("Simple Interest = " + SI);
    }
}



sql task

CREATE DATABASE student;

USE student; 

CREATE TABLE STUDENT(
id INT PRIMARY KEY,
name VARCHAR(50),
age INT
);


INSERT into STUDENT VALUES(1,'Abdullah',24);
INSERT into STUDENT VALUES(2,'Umar',22);
INSERT into STUDENT VALUES(3,'Saad',20);
INSERT into STUDENT VALUES(4,'Tayyab',18);



select * from student;

update student
set age=19
where id=2;

delete from student
where id=1;

SELECT * FROM student;

