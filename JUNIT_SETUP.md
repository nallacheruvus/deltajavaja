# JUnit Setup Guide

## Quick Setup Instructions

To use the test suite, you need to download the JUnit and Hamcrest JAR files into the `lib/` directory.

## Method 1: Manual Download

### Download Links:
1. **JUnit 4.13.2**
   - Download from: https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar
   - Place in: `lib/junit-4.13.2.jar`

2. **Hamcrest Core 1.3**
   - Download from: https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar
   - Place in: `lib/hamcrest-core-1.3.jar`

### Directory Structure After Download:
```
FirstProj/
├── lib/
│   ├── junit-4.13.2.jar
│   └── hamcrest-core-1.3.jar
├── src/
├── bin/
├── .classpath
├── run_tests.bat
├── compile.bat
└── test_single.bat
```

## Method 2: Using Maven/Gradle

If you have Maven configured, you can use this command to download JARs:
```bash
mvn dependency:copy-dependencies -DoutputDirectory=lib
```

Add this to your pom.xml:
```xml
<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.13.2</version>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>org.hamcrest</groupId>
    <artifactId>hamcrest-core</artifactId>
    <version>1.3</version>
    <scope>test</scope>
</dependency>
```

## Method 3: Eclipse IDE

If using Eclipse:
1. Right-click on project → Properties
2. Go to Java Build Path → Libraries tab
3. Click "Add Library" → Select JUnit
4. Choose JUnit 4 version

## Verification

After placing the JAR files, verify the setup:

1. Run compile script to check if libraries are recognized:
   ```batch
   compile.bat
   ```

2. If successful, you'll see "Compilation successful!" message

3. Then run the full test suite:
   ```batch
   run_tests.bat
   ```

## Troubleshooting

### Error: "Cannot find symbol JUnit"
- Ensure JAR files are in `lib/` directory
- Check `.classpath` file contains correct library paths
- Verify file names match exactly (case-sensitive on some systems)

### Error: "ClassNotFoundException: org.junit.runner.JUnitCore"
- Verify junit-4.13.2.jar exists and is readable
- Check CLASSPATH in batch scripts is correct

### Error: "ClassNotFoundException: org.hamcrest"
- Verify hamcrest-core-1.3.jar exists in lib/ directory
- May need to clean bin/ directory and recompile

## Alternative Library Versions

You can also use newer versions:

- JUnit 4.13.2 (Recommended - current)
- JUnit 5.x (Requires different test annotations)
- Hamcrest 2.x (Updated version)

For different versions, update the JAR file names in:
- `.classpath`
- `run_tests.bat`
- `compile.bat`
- `test_single.bat`
