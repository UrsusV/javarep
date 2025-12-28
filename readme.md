# Java Data Structures & Algorithms Applications Repository

This repository contains short, focused programs that demonstrate practical use cases of various data structures and algorithms. Each program is designed to help you grasp the essence of a specific data structure or algorithm through hands-on examples.

## Purpose

The goal of this repository is to provide clear, practical examples that make it easier to understand:
- How data structures work in real-world scenarios
- When and why to use specific algorithms
- The core concepts behind each data structure or algorithm

Each program focuses on a single data structure or algorithm concept, making it easier to learn and understand.

## Java Version

This repository uses **Java 25.0.1** (Java SE Runtime Environment).

## How to Run a Java File

### Prerequisites
- Ensure Java is installed on your machine
- Verify installation by running: `java -version`

### Steps to Run

1. **Navigate to the directory** containing the Java file:
   ```bash
   cd path/to/directory/containing/java/file
   ```

2. **Compile the Java file:**
   ```bash
   javac filename.java
   ```
   This creates a `.class` file (bytecode)

3. **Run the compiled program:**
   ```bash
   java filename
   ```
   Note: Use the class name (without `.java` extension)

### Example
```bash
# Navigate to the project directory
cd duplicate_email_remover

# Compile
javac mailRemover.java

# Run
java mailRemover
```

### Quick Tips
- Make sure you're in the correct directory where the `.java` file is located
- The class name in `java filename` must match the public class name in your file
- After making changes to your code, recompile with `javac` before running again
- To clean up compiled files: `Remove-Item *.class` (PowerShell) or `rm *.class` (Linux/Mac)

## Repository Structure

Each program is organized in its own directory and includes:
- The main Java implementation file
- A practical use case demonstrating the data structure/algorithm
- Clear code comments explaining key concepts

## Contributing

Feel free to add more examples or improve existing ones. Each program should:
- Focus on a single data structure or algorithm
- Include clear, practical use cases
- Be well-commented for educational purposes

