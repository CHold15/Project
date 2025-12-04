LifeLedger – Personal Finance Manager (Starter Project Skeleton)

Requirements:
- Java 17 or later
- JUnit 5 for running unit tests

How to compile and run:
1. Ensure that the 'src' directory is on your classpath.
2. Compile all Java sources, for example:
   javac -d bin $(find src -name "*.java")
3. Run the application:
   java -cp bin cop4331.lifeledger.Main

How to run tests (example if using a build tool or IDE):
- Import this project into IntelliJ / Eclipse / VS Code as a Java project.
- Mark 'tests' as the test source folder.
- Ensure JUnit 5 is on your test classpath.
- Run the test classes in 'cop4331.lifeledger.tests'.

Project structure:
- src/        : Java source files organized by package (MVC structure).
- tests/      : JUnit test classes.
- docs/       : Requirements, design, and final report documents.
- javadocs/   : Generated API documentation.
- bin/        : Compiled .class files (output directory).

NOTE: LifeLedger.jar is not built automatically in this skeleton.
After compiling, you can create a JAR with:
   jar --create --file LifeLedger.jar -C bin .
