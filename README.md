# Java Interview Toolkit

A beginner-friendly collection of reusable Java utilities, classic data structures, and algorithms. The project emphasizes readable implementations, documented edge cases, and automated tests.

[![Java CI](https://github.com/nithish31105/java-interview-toolkit/actions/workflows/ci.yml/badge.svg)](https://github.com/nithish31105/java-interview-toolkit/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17%2B-orange)
![License](https://img.shields.io/badge/License-MIT-blue)

## Features
- **Strings:** palindrome, reversal, character frequencies, anagram checks, first unique character.
- **Arrays:** second-largest distinct value, move zeroes, two-sum, maximum subarray sum.
- **Searching and sorting:** binary search and merge sort.
- **Data structures:** generic stack and circular queue implementations.
- **Recursion:** factorial and Fibonacci with input validation.

## Requirements
- JDK 17+
- Maven 3.8+

## Build and test
```bash
mvn clean test
```

## Quick start
```java
import com.nithish.toolkit.strings.StringAlgorithms;
System.out.println(StringAlgorithms.isPalindrome("level")); // true
```

## Project layout
```text
src/main/java/com/nithish/toolkit/
  strings/       String algorithms
  arrays/        Array algorithms
  searching/     Search and sort
  datastructures/Stack and queue
  recursion/     Recursive examples
src/test/java/   JUnit 5 tests
```

## Contributing
Bug reports, documentation improvements, tests, and focused feature additions are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md), open an issue before large changes, and submit a pull request with tests.

## Scope
This is an educational toolkit, not a claim of production-grade or widely adopted software. Features and compatibility will evolve through reviewed contributions.

## License
MIT. See [LICENSE](LICENSE).
