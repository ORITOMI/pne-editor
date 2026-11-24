# MAPD_PETRI_GRP_6
GitHub project for the Java Petri project.
## 1. General architecture of the project
_This project is currently using openjdk-26._

This project is divided in two folders : 
* documentation : a folder with the generated Javadoc that explains how methods and constructors works
* src : a folder with 3 sub-folders. main, which is the source code, tests, which are the unit tests and the integration tests, and exception, which is the handling of exception in this code.
## 2. Class diagram
The project is organized around this class diagram : 

![class diagram](images/0_class_diagram.png)

## 3. UT/IT Architecture
In this project, every methods are tested separatedly in the UnitTests.java class.
To run the unit tests, run this file.
Besides, integration tests, which are tests that check if the petrinet is working in real cases condition, can be tested by running the IntegrationTests.java class.

## 4. Run the project 
To run the project, we recommend you to use Java 26 (the one we used) and install the latest version of JUnit (for the test phase).
