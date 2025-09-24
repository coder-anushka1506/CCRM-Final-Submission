Campus Course & Records Manager (CCRM)

This project is a comprehensive, console-based Java application designed to manage an educational institute's student, course, and enrollment records. It provides a full suite of administrative tools, from creating and updating students and courses to exporting data and creating backups.

How to Run
JDK Version: Java 17 or later is recommended.

IDE: This project is designed to be run from an IDE like Eclipse.

Steps to Run:

Import the project into your Eclipse workspace (File > Import > General > Existing Projects into Workspace).

Locate the CCRMApp.java file inside the src/edu/ccrm/cli package.

Right-click on the CCRMApp.java file.

Select "Run As > Java Application".

Notes on Enabling Assertions: To enable assertions in Eclipse, go to Run > Run Configurations..., select your CCRMApp configuration, go to the Arguments tab, and in the VM arguments box, type -ea.

Core Java Concepts Demonstrated (Mapping Table)
This table maps the project requirements to the specific files and classes where they are implemented.

Concept / Requirement

File / Class / Method

OOP - Inheritance

Student.java and Instructor.java extend Person.java.

OOP - Abstraction

Person.java is an abstract class with an abstract method.

OOP - Encapsulation

All domain classes use private fields with public getters/setters.

OOP - Polymorphism

getProfile() is overridden in Student and Instructor.

Design Pattern - Builder

Course.java uses a static nested Builder class.

Design Pattern - Singleton

AppConfig.java implements the Singleton pattern.

Java SE - Lambdas & Streams

CourseService.java & DataIOService.java use streams.

Java SE - NIO.2 File I/O

DataIOService.java uses Path and Files for I/O.

Java SE - Recursion

DataIOService.java uses the calculateDirectorySize() method.

Java SE - Custom Exceptions

EnrollmentException.java is thrown by EnrollmentService.

Java SE - Enums with Fields

Grade.java has a constructor and gradePoint field.

Java SE - Date/Time API

Enrollment.java & DataIOService.java use LocalDate/LocalDateTime.

Java Architecture Explained
Evolution of Java
1996 - JDK 1.0: The initial release of Java.

2004 - Java 5 (J2SE 5.0): A major release that introduced Generics, Enums, Autoboxing, and Annotations.

2014 - Java 8: A landmark release that brought Lambda Expressions, the Stream API, a new Date/Time API, and functional interfaces.

2017 - Java 9: Introduced the Java Platform Module System (JPMS).

2018/2021 - Java 11 & 17: Long-Term Support (LTS) releases focusing on performance, stability, and new language features like the var keyword.

Java ME vs. SE vs. EE
Feature

Java ME (Micro Edition)

Java SE (Standard Edition)

Java EE (Enterprise Edition)

Target

Small, resource-constrained devices.

General-purpose desktop, server, and console applications.

Large-scale, distributed, network-based enterprise applications.

Core API

A small subset of the Java SE API.

The foundational, core Java API (Core Java).

A superset of the Java SE API with additional libraries.

Use Case

Embedded systems, early mobile apps.

Desktop applications (like this project), servers.

Web services, e-commerce platforms, banking software.

JDK, JRE, and JVM
JVM (Java Virtual Machine): An abstract machine that provides the runtime environment to execute Java bytecode. It is what makes Java "platform-independent".

JRE (Java Runtime Environment): The software package that contains everything needed to run a compiled Java application. It includes the JVM and core Java libraries.

JDK (Java Development Kit): A superset of the JRE. It contains everything in the JRE, plus the tools necessary to develop Java applications, such as the compiler (javac) and debugger.

Errors vs. Exceptions
Error: Represents serious, unrecoverable problems related to the runtime environment itself, such as OutOfMemoryError or StackOverflowError. Applications should not try to catch these.

Exception: Represents conditions that an application might want to catch and handle. These are recoverable issues, divided into checked exceptions (like IOException) which must be handled, and unchecked exceptions (like NullPointerException) which are typically programming errors.

Setup Instructions
1. Installing Java on Windows
Download the JDK: Go to a reputable source like Adoptium (Eclipse Temurin) and download the installer for a recent LTS version of the Java Development Kit (JDK), such as JDK 17.

Run the Installer: Run the downloaded installer and follow the on-screen instructions, accepting the default settings.

Set Environment Variables:

Search for "Edit the system environment variables" in the Windows search bar and open it.

Click on the "Environment Variables..." button.

Under "System variables," click "New..." and create a variable named JAVA_HOME with the path to your JDK installation (e.g., C:\Program Files\Java\jdk-17).

Find the Path variable, select it, click "Edit...", and add a new entry: %JAVA_HOME%\bin.

Verify Installation: Open a new command prompt and type java -version. It should display the version of the JDK you installed.

(ADD YOUR SCREENSHOT OF java -version COMMAND OUTPUT HERE)

2. Setting up the Project in Eclipse
Clone the Repository: First, clone this project from GitHub to your local machine using git clone.

Launch Eclipse IDE: Start the Eclipse IDE.

Import Project:

Go to the menu File > Import....

In the window that opens, expand the General folder and select Existing Projects into Workspace. Click Next.

Click the Browse... button next to "Select root directory".

Navigate to and select the project folder you cloned from GitHub.

Make sure your project appears in the "Projects:" list and is checked, then click Finish.

Run the Application:

In the "Package Explorer," navigate to src > edu.ccrm.cli.

Right-click on CCRMApp.java and select Run As > Java Application. The main menu will appear in the console.

(ADD YOUR SCREENSHOT OF THE ECLIPSE PROJECT SETUP HERE)