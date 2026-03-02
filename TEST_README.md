# FirstProj - Test Suite Documentation

## Overview
This project includes a comprehensive JUnit test suite covering all main classes and interfaces.

## Test Structure

### Test Classes

#### Interface Tests (com.sa.inte)
- **IFaceATest**: Tests for IFaceA functional interface
- **IFaceBTest**: Tests for IFaceB (string reversal interface)
- **IFaceCTest**: Tests for IFaceC (square root interface with default/static methods)
- **NoteBooksTest**: Tests for NoteBooks data class

#### Implementation Tests (com.sa.mn)
- **MnClsTest**: Tests for MnCls main class
- **IFaceAImplTest**: Tests for IFaceAImpl (IFaceA implementation)
- **MnClsATest**: Tests for MnClsA (anonymous interface implementations)
- **MnClsBTest**: Tests for MnClsB (lambda expressions)

## JUnit Configuration

### Classpath Setup
The `.classpath` file has been updated to include:
- `lib/junit-4.13.2.jar` - JUnit 4.13.2 testing framework
- `lib/hamcrest-core-1.3.jar` - Hamcrest matchers for assertions

### Required Libraries
Place the following JAR files in the `lib/` directory:
1. junit-4.13.2.jar
2. hamcrest-core-1.3.jar

## Running Tests

### Option 1: Run All Tests
Execute the main test runner script:
```batch
run_tests.bat
```
This will compile all source files and run all available JUnit tests.

### Option 2: Compile Only
To compile all source files without running tests:
```batch
compile.bat
```

### Option 3: Run Single Test
To run a specific test class:
```batch
test_single.bat <test_class_name>
```

**Examples:**
```batch
test_single.bat inte.IFaceATest
test_single.bat mn.MnClsTest
test_single.bat inte.NoteBooksTest
```

## Test Coverage

### IFaceATest
- Interface instantiation
- Lambda implementation
- Method execution

### IFaceBTest
- String reversal functionality
- Edge cases (empty strings, single characters)
- Multiple reversal algorithms

### IFaceCTest
- Square root calculation
- Zero value handling
- Default method execution
- Static method execution

### NoteBooksTest
- Constructor variants
- Getter/setter methods
- ToString output
- Constructor with parameters

### MnClsTest
- Class instantiation
- Math calculations
- Hypot function verification

### IFaceAImplTest
- Interface implementation
- Method execution
- Instance of checks

### MnClsATest
- Anonymous class implementations
- String repeat method
- Lambda expressions

### MnClsBTest
- Lambda expressions
- String reversal with various implementations
- Mathematical operations

## Compilation Details

All Java files are compiled to the `bin/` directory with the following classpath:
- `bin/` - Compiled classes
- `lib/junit-4.13.2.jar` - JUnit library
- `lib/hamcrest-core-1.3.jar` - Hamcrest library

## Notes

- All test scripts are batch files for Windows compatibility
- Tests use JUnit 4 annotation style (@Test, @Before)
- Assertions use JUnit Assert methods
- No external dependencies beyond JUnit and Hamcrest
- Tests cover both positive cases and edge cases
