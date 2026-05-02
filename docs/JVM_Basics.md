# JVM Basics

## JDK vs JRE vs JVM

| Term | Full Form | What it does |
|------|-----------|--------------|
| **JDK** | Java Development Kit | Everything you need to *write and compile* Java code. Includes the compiler (`javac`), debugger, and the JRE. |
| **JRE** | Java Runtime Environment | Everything you need to *run* compiled Java programs. Includes the JVM and core libraries. Does NOT include the compiler. |
| **JVM** | Java Virtual Machine | The engine that actually *executes* Java bytecode line by line on your machine. |

**Simple analogy:**  
- The JDK is a full workshop — you can build and run things.  
- The JRE is just the showroom — you can only run finished products.  
- The JVM is the engine inside both.

---

## What is Bytecode?

When you compile a `.java` source file with `javac`, it does NOT produce native machine code (like a C++ compiler would). Instead, it produces **bytecode** — a platform-neutral intermediate format stored in `.class` files.

Bytecode is a set of low-level instructions designed specifically for the JVM, not for any particular CPU or OS.

---

## Write Once, Run Anywhere

Because `javac` produces bytecode (not native machine code), the same `.class` file can run on any machine that has a JVM installed — whether that machine runs Windows, macOS, or Linux.

Each operating system has its own JVM implementation that knows how to translate the bytecode into instructions the local CPU understands. Your code stays the same; the JVM handles the platform differences beneath the surface. This is the core promise of Java: **"Write Once, Run Anywhere"** — you compile your code once, and ship the `.class` files anywhere.
