# simpleGradle

A simple Gradle Java project with debugging support.

## Building the Project

To build the project:

```bash
.\gradlew.bat build
```

On Linux/Mac:
```bash
./gradlew build
```

## Running the Project

To run the project normally:

```bash
.\gradlew.bat run
```

Or directly with Java:
```bash
java -cp "build/classes/java/main;build/libs/*" org.example.Main
```

## Running with Debugger (Port 5003)

To run the project with the debugger listening on port 5003:

**Windows:**
```bash
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=5003 -cp "build/classes/java/main;build/libs/*" org.example.Main
```

**Linux/Mac (use `:` instead of `;` for classpath):**
```bash
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=y,address=5003 -cp "build/classes/java/main:build/libs/*" org.example.Main
```

**Note:** The `suspend=y` parameter means the application will wait for a debugger to attach before starting execution.

## Attaching Debugger

1. Start the application with the debugger enabled (see commands above)
2. The application will wait for a debugger to attach (due to `suspend=y`)
3. In VS Code, use the "Attach to Debugger (Port 5003)" configuration from the Run and Debug panel
4. Set breakpoints in your code
5. The debugger will attach and execution will resume

## Debug Configuration

The project includes a VS Code launch configuration (`.vscode/launch.json`) that allows you to attach to the running process on port 5003.

