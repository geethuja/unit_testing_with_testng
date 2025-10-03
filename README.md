# unit_testing_with_testng
This project demonstrates unit testing in Java using the TestNG framework.
It includes a simple Calculator class with add and multiply methods, along with TestNG-based test cases.

📂 Project Structure
calculator-testng/
 ├── src
 │   ├── main
 │   │   └── java
 │   │       └── Calculator.java
 │   └── test
 │       └── java
 │           └── CalculatorTest.java
 ├── pom.xml
 └── testng.xml

⚙️ Requirements

Java 8 or higher

Maven or Gradle

TestNG dependency

▶️ Running Tests
Using IDE

Right-click the CalculatorTest.java → Run with TestNG.

Using Maven

Run all tests: mvn test

Run with a specific testng.xml:  mvn clean test -DsuiteXmlFile=testng.xml

📊 Reports

After running, TestNG automatically generates reports under:   /test-output/index.html
Open it in a browser to see detailed results.
