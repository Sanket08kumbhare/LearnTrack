# JVM Basics

## What is JDK, JRE, and JVM?

Think of them as three nested boxes, each one containing the next.

### JVM — Java Virtual Machine

The JVM is a program that runs Java applications. It reads a special file format called **bytecode** (files ending in `.class`) and executes the instructions on whatever operating system it is running on. The JVM itself is different for Windows, macOS, and Linux — but the bytecode it reads is identical on all of them.

### JRE — Java Runtime Environment

The JRE is the JVM **plus** the standard Java libraries (pre-written code for things like reading files, working with collections, formatting dates, etc.). If you only want to *run* a Java application that someone else built, you need the JRE.

### JDK — Java Development Kit

The JDK is the JRE **plus** developer tools — most importantly:

- `javac` — the compiler that converts your `.java` source files into `.class` bytecode files
- `javadoc` — generates HTML documentation from code comments
- `jar` — packages compiled code into distributable archives

If you want to *write and compile* Java code, you need the JDK.

**Summary table:**

| Tool | Contains | Use case |
|------|----------|----------|
| JVM  | Bytecode executor only | Runs `.class` files |
| JRE  | JVM + standard libraries | Run Java apps |
| JDK  | JRE + compiler + tools | Develop Java apps |

---

## What is Bytecode?

When you write Java code in a `.java` file and run `javac`, the compiler does **not** produce machine code (like a C or C++ compiler would). Instead it produces **bytecode** — a compact, platform-neutral instruction set stored in `.class` files.

Bytecode is not readable by humans (it looks like binary gibberish), and it cannot be executed directly by the CPU. The JVM reads the bytecode at runtime and translates it into the real machine instructions that your specific CPU understands.

This two-step process (compile once → run anywhere) is what makes Java portable.

---

## "Write Once, Run Anywhere"

This is Java's most famous promise. Here is what it means in practice:

You write your Java code once on, say, a Windows laptop. You compile it with `javac` and get `.class` files containing bytecode. You can then copy those exact same `.class` files to a Linux server or a macOS machine, and as long as a JVM is installed there, the program will run without any changes or recompilation.

Before Java, developers had to maintain separate versions of their programs for each operating system because compiled code was tied to a specific CPU and OS. Java solved this by introducing the JVM as a portable "middle layer" — the JVM handles the platform differences so the developer does not have to.

In the LearnTrack project, you can compile the code on any machine with JDK 17, and the resulting `.class` files will run on any other machine that has JRE 17 or later installed.
