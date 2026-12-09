# JUnit practice with Java, Maven and Eclipse

This folder contains my basic JUnit practice: writing normal Java methods, calling them from tests, and checking the results with assertions.

## Projects in this folder

| Project | Setup | Practice |
| --- | --- | --- |
| [junit_01](junit_01/) | Maven, JUnit 4 | `Calc.divide(10, 5)` should return `2` |
| [Junit_02](Junit_02/) | Plain Java, JUnit 5 | Reverse one word: `java` becomes `avaj` |
| [junit_03](junit_03/) | Plain Java, JUnit 5 | Separate tests for one word and multiple words |
| [junit_04](junit_04/) | Plain Java, JUnit 5 | Calculate square and circle areas |
| [junit5-06maven](junit5-06maven/) | Maven, JUnit 5, Java 14 target | `Shapes` with `TestTrail`, including an intentional assertion failure |

Maven is a build tool. JUnit is a testing framework. A Maven project still contains normal Java classes; Maven manages dependencies, compilation, test execution and packaging.

## Plain Java project vs Maven Java project: which should I use?

Java is the programming language used to write classes such as `ReverseString` and `Shapes`. The JDK provides tools to compile and run that code. Maven is an additional tool that organizes and automates how a Java project is built. Both project types use Java.

When Eclipse offers **Java Project** and **Maven Project**, the choice is about how to manage the project:

| Question | Plain Java project | Maven Java project |
| --- | --- | --- |
| Why create it? | Start writing and running Java with little setup | Give the project a defined build, dependency list and packaging process |
| Where is application code? | Source folders configured in Eclipse; our examples use `src` | Conventionally `src/main/java` |
| Where are tests? | A source folder such as `test`, configured in Eclipse | Conventionally `src/test/java` |
| How is JUnit added? | Add the JUnit library through Eclipse's build path | Declare the JUnit dependency in `pom.xml` |
| How are external libraries managed? | Configure libraries and their versions manually or through IDE facilities | Declare versions in the POM; Maven resolves dependencies and their required libraries |
| How is it built? | Eclipse builds the configured source folders; command-line builds need their own setup | Maven follows a standard lifecycle, such as `compile`, `test` and `package` |
| How is a JAR created? | For example, use Eclipse's JAR export wizard | Run `mvn package`; the configured packaging here is `jar` |
| How does someone else build it? | They need the source, libraries and matching build configuration | With a suitable JDK and Maven, they can use the POM to resolve libraries and run the same build commands |

### When a plain Java project is useful

Use it for small exercises: learning loops, methods, strings, linked lists, or trying a few JUnit assertions. There are fewer build concepts to learn before starting.

For example, `junit_03` lets me focus on reversing strings and checking different inputs. `junit_04` lets me practise square-area and circle-area tests. Eclipse supplies the configured JUnit library and runs the tests.

### When a Maven project is useful

Use it when the project needs several libraries, repeatable builds, command-line test execution, team collaboration, or automated builds on a CI server. Keeping dependencies and build settings in `pom.xml` makes the setup easier to share and maintain.

For example, `junit5-06maven` uses the same `Shapes` calculations, but Maven manages JUnit and the compiler/test plugins. Running `mvn test` executes the tests, and `mvn package` also creates the JAR when the tests pass. A CI server can run those same commands without opening Eclipse.

Maven adds configuration to understand, and the first build normally needs network access to download dependencies. Later builds can reuse cached artifacts. It is useful even for a small project when the goal is to learn build tools or share a repeatable setup.

### My choice for these exercises

| Goal | Suitable choice |
| --- | --- |
| Practise Java syntax or solve one DSA problem | Plain Java project |
| Learn `@Test`, assertions and test failures in Eclipse | Either; plain Java is a quick starting point |
| Learn dependency management and build plugins | Maven Java project |
| Run tests from a terminal or CI server | Maven Java project |
| Build an application with several libraries or contributors | Maven Java project is usually easier to maintain |

Moving an exercise to Maven usually means placing the existing classes under `src/main/java`, placing tests under `src/test/java`, and adding the dependencies/plugins to `pom.xml`. The Java algorithm and test assertions can remain the same when the JUnit version stays the same. Maven does not make the algorithm faster or change what the method calculates.

## How a basic JUnit test works

1. Write a normal Java class and a method that returns a result.
2. Create a separate test class.
3. Mark each test method with `@Test`.
4. Create an instance of the class being tested.
5. Call its method and compare the actual result with the expected result.

```java
assertEquals(expected, actual);
```

The expected value comes first. Matching values pass; different values produce an assertion failure. JUnit runs the test methods, so the test class does not need a `main()` method.

JUnit 5 imports:

```java
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
```

The older `junit_01` uses JUnit 4 imports: `org.junit.Test` and `org.junit.Assert`. Use the imports that match the project's dependency.

## Create a plain Java project in Eclipse

This is the approach used for `Junit_02`, `junit_03` and `junit_04`.

1. Select **File → New → Java Project**, enter a project name, and choose an installed JDK.
2. Under `src`, create the package `com.java.learning` and the normal Java class.
3. Right-click the project → **New → Source Folder**, and create `test`.
4. Under `test`, create the same package, `com.java.learning`.
5. Select **File → New → JUnit Test Case** (or **New → Other → Java → JUnit → JUnit Test Case**).
6. Choose **JUnit Jupiter / JUnit 5**, select `test` as the source folder, and enter the test class name.
7. Accept the option to add the JUnit library to the build path if Eclipse asks.

You can also add it through **Project Properties → Java Build Path → Libraries → Add Library → JUnit → JUnit 5**.

```text
junit_04/
├── src/com/java/learning/Shapes.java
└── test/com/java/learning/ShapesTest.java
```

## Reverse-string practice

The normal class belongs in `src/com/java/learning/ReverseString.java` in the plain Java projects:

```java
package com.java.learning;

public class ReverseString {
    public String reverseString(String str) {
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }
}
```

The method swaps characters from both ends until the pointers meet. It reverses the complete string, including spaces.

In the test class, use a separate `@Test` method for each case:

```java
@Test
void testReverseString_OneWord() {
    ReverseString reverse = new ReverseString();
    assertEquals("avaj", reverse.reverseString("java"));
}

@Test
void testReverseString_MultipleWords() {
    ReverseString reverse = new ReverseString();
    assertEquals("ysae si avaj", reverse.reverseString("java is easy"));
}
```

More cases to practise adding:

| Input | Expected result | Reason |
| --- | --- | --- |
| `""` | `""` | Empty string |
| `"a"` | `"a"` | One character |
| `"madam"` | `"madam"` | Palindrome |
| `"ab cd"` | `"dc ba"` | Spaces are reversed too |

The current implementation does not handle `null`; calling it with `null` throws `NullPointerException`. Decide the intended behavior before adding a null-input test.

## Shapes practice

The normal Java class contains the calculations:

```java
package com.java.learning;

public class Shapes {
    public double computeSquareArea(double length) {
        return length * length;
    }

    public double computeCircleArea(double radius) {
        return 3.14 * radius * radius;
    }
}
```

`ShapesTest` in `junit_04` creates a `Shapes` instance and checks both methods:

```java
Shapes shape = new Shapes();

@Test
void testcomputeSquareArea() {
    assertEquals(576, shape.computeSquareArea(24));
}

@Test
void testcomputeCircleArea() {
    assertEquals(78.5, shape.computeCircleArea(5), 0.0001,
            "Area of circle is incorrect");
}
```

The circle example uses `3.14` for pi. The `0.0001` argument allows a small difference when comparing `double` results.

Additional practice cases: square side `0` gives `0`, side `2.5` gives `6.25`, and circle radius `0` gives `0`. The current methods do not validate negative inputs; validation would need an explicit requirement and implementation.

## Create the Maven version in Eclipse

1. Select **File → New → Maven Project**.
2. Select **Create a simple project (skip archetype selection)**.
3. Enter group ID `com.java`, artifact ID `junit5-06maven`, version `0.0.1-SNAPSHOT`, and packaging `jar`.
4. Create the package `com.java.learning` under both `src/main/java` and `src/test/java`.
5. Put `Shapes.java` under `src/main/java` and `TestTrail.java` under `src/test/java`.
6. Add the JUnit dependency and build plugins in `pom.xml`.
7. Right-click the project → **Maven → Update Project → OK** to load the configuration.

```text
junit5-06maven/
├── pom.xml
├── src/main/java/com/java/learning/Shapes.java
├── src/test/java/com/java/learning/TestTrail.java
└── target/                       generated classes and test reports
```

This follows the [standard Maven directory layout](https://maven.apache.org/guides/introduction/introduction-to-the-standard-directory-layout.html). To practise reverse-string tests with Maven, put `ReverseString.java` and `ReverseStringTest.java` in the corresponding `src/main/java` and `src/test/java` package folders. The method and assertion code can stay the same.

### Maven configuration

See the complete [pom.xml](junit5-06maven/pom.xml). It uses these properties and dependency:

```xml
<properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.source>14</maven.compiler.source>
    <maven.compiler.target>14</maven.compiler.target>
    <maven.compiler.release>14</maven.compiler.release>
    <junit.jupiter.version>5.14.5</junit.jupiter.version>
</properties>

<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <version>${junit.jupiter.version}</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

The build also declares `maven-compiler-plugin` version `3.16.0` and `maven-surefire-plugin` version `3.6.1` inside `<build><plugins>`.

- The compiler plugin compiles normal classes and tests. `release=14` targets Java 14 bytecode and APIs, even when Maven runs on a newer JDK such as Java 21.
- Surefire runs the JUnit tests during `mvn test`.
- `scope=test` makes JUnit available for tests without adding it to the application's runtime dependencies.
- `SNAPSHOT` identifies a development version. `jar` is the packaging type.

JUnit 5 needs Java 8 or higher, but this project's Java 14 target needs a JDK that supports compiling for Java 14. Older compiler-plugin versions could default to Java 1.5; explicit settings avoid relying on defaults.

### Current TestTrail example

`TestTrail.java` uses the class name requested for this project:

```java
package com.java.learning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class TestTrail {
    @Test
    void test() {
        assertEquals(6, 6);
    }

    @Test
    void testcomputeSquareArea() {
        Shapes shape = new Shapes();
        assertEquals(574, shape.computeSquareArea(24));
    }
}
```

This deliberately keeps the screenshot's incorrect expected value of `574`. The actual answer is `576`, so the current result is **2 tests run, 1 passed, 1 failed**. To make the square test pass, change its expected value to `576`.

## Test-driven development practice

1. **Red:** write a test with the correct expected result before implementing the behavior. A placeholder such as `return 0` makes the square-area test fail.
2. **Green:** implement `return length * length` so the test expecting `576` passes.
3. **Refactor:** improve the code while keeping the tests passing.

An intentionally wrong expected value is useful for learning failure messages. In TDD, the test should describe the intended correct behavior.

## Import existing projects into Eclipse

Creating a folder on disk does not automatically add it to Eclipse's workspace.

For plain Java projects:

1. Select **File → Import → General → Existing Projects into Workspace**.
2. Browse to a project folder, such as `C:\java-dsa\04_Junit\junit_04`.
3. Select the project, leave **Copy projects into workspace** unchecked, and click **Finish**.

For Maven projects:

1. Select **File → Import → Maven → Existing Maven Projects**.
2. Browse to `C:\java-dsa\04_Junit\junit5-06maven` (or `junit_01`).
3. Select its `pom.xml` and click **Finish**. Allow dependency downloads to finish.

If a project is already imported, select it and press **F5** to refresh changes made outside Eclipse.

## Run tests in Eclipse

1. Open a test class such as `ReverseStringTest`, `ShapesTest` or `TestTrail`.
2. Right-click the class → **Run As → JUnit Test**.
3. Read the JUnit view: green means the tests passed; red means a test failed or an error occurred.
4. Select a failed test to see the expected value, actual value and failure trace.

To run all tests, right-click the project → **Run As → JUnit Test**. To run one method, select that method and use the same action. See [Eclipse's JUnit run guide](https://help.eclipse.org/latest/topic/org.eclipse.jdt.doc.user/gettingStarted/qs-junit.htm).

For the Maven build, use **Run As → Maven test**, or **Run As → Maven build…** with goals `clean test`. Goals `clean package` run the tests and build a JAR if they pass.

From a terminal at the repository root:

```powershell
mvn -f 04_Junit/junit5-06maven/pom.xml clean test
mvn -f 04_Junit/junit5-06maven/pom.xml -Dtest=TestTrail test
```

The current intentional assertion failure makes Maven report `BUILD FAILURE`. Reports are under `junit5-06maven/target/surefire-reports/`.

## Fix Java version mismatches

Example error: `class file version 69.0 ... only recognizes class file versions up to 65.0`.

| Class file version | Java version |
| --- | --- |
| 58 | Java 14 |
| 65 | Java 21 |
| 69 | Java 25 |

This means Java 25 compiled the class, but Java 21 is running it. A newer runtime can normally run older class files; an older runtime cannot run newer class files.

For `junit5-06maven`:

1. Press **F5**, then use **Maven → Update Project**.
2. Open **Project Properties → Java Compiler** and confirm the project-specific compliance and target are Java 14. The project includes `.settings/org.eclipse.jdt.core.prefs` for this.
3. Under **Java Build Path → Libraries**, check the JRE System Library uses a suitable installed JDK. If JavaSE-14 is unbound, configure a compatible installed JDK through **Window → Preferences → Java → Installed JREs / Execution Environments**.
4. Under **Run → Run Configurations → JUnit → your test → JRE**, select a compatible runtime, such as Java 21.
5. Use **Project → Clean**, rebuild the project and rerun the test.

For the plain Java projects, check the same compiler and launch settings. Some existing project files target Java 25; use Java 25 to run those classes, or lower their compiler target to match the runtime and rebuild.

If `@Test` cannot be resolved, check the JUnit library/dependency and imports. If a test is not found, check that its folder is a source folder and that **Run As → JUnit Test** is being used.

## References

- [JUnit 5 assertions](https://docs.junit.org/5.14.5/writing-tests/assertions.html)
- [JUnit 5 overview and supported Java versions](https://docs.junit.org/5.14.5/overview.html)
- [Maven compiler plugin](https://maven.apache.org/plugins/maven-compiler-plugin/)

