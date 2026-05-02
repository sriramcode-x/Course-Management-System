# Setup Instructions

## JDK Version

This project is built and tested with **Java 21 (LTS)**.  
Verify your installation with:

```bash
java -version
javac -version
```

Expected output (example):
```
openjdk version "21.0.3" 2024-04-16
```

---

## How to Compile & Run

### From the terminal (no IDE)

```bash
# 1. Navigate to the project root
cd LearnTrack

# 2. Compile all Java files into the out/ directory
find src -name "*.java" | xargs javac -d out

# 3. Run the application
java -cp out com.airtribe.learntrack.ui.Main
```

### From IntelliJ IDEA

1. Open **File → Open** and select the `LearnTrack` folder.
2. Mark `src` as **Sources Root** (right-click → Mark Directory as → Sources Root).
3. Open `Main.java` and click the ▶ Run button next to `main()`.

---

## Hello World Verification

Before running LearnTrack, confirm Java is working by creating a quick test:

```java
// HelloWorld.java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

```bash
javac HelloWorld.java
java HelloWorld
# Output: Hello, World!
```
