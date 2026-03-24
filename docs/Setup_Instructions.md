# Setup Instructions

## JDK Version Used

**JDK 17** (Long-Term Support release)

Download from: https://adoptium.net  
Choose: **Eclipse Temurin 17 (LTS)**

---

## Installation Steps

### Windows

1. Download the `.msi` installer from https://adoptium.net
2. Run the installer — tick **"Set JAVA_HOME"** and **"Add to PATH"** checkboxes
3. Open a new Command Prompt and verify:

```
java -version
javac -version
```

Expected output:
```
java version "17.x.x" ...
javac 17.x.x
```

### macOS

Using Homebrew (recommended):
```bash
brew install --cask temurin@17
java -version
```

### Linux (Ubuntu / Debian)

```bash
sudo apt update
sudo apt install temurin-17-jdk
java -version
```

---

## Hello World — Verification

Create a file called `Hello.java` anywhere on your computer:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run:

```bash
javac Hello.java
java Hello
```

Expected output:
```
Hello, World!
```

If you see the output above, your Java environment is correctly set up.

---

## VS Code Setup

1. Install **Visual Studio Code**: https://code.visualstudio.com
2. Install the extension: **Extension Pack for Java** (by Microsoft)
3. Open the `LearnTrack` folder in VS Code
4. VS Code will auto-detect the Java project
5. Click ▶ Run above the `main` method in `Main.java`

The extension handles compiling for you — no terminal needed.
