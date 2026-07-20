# Maven Build Configuration Guide

## Core capabilities
1. Build automation
    - Compiles source code
    - Runs tests
    - Packages artifacts (JAR, WAR, EAR)
    - Manages the build lifecycle
2. Dependency management
    - Downloads dependencies from repositories (Maven Central, etc.)
    - Resolves transitive dependencies
    - Manages versions and conflicts
    - Caches dependencies locally
3. Project structure
    - Standard directory layout (src/main/java, src/test/java, etc.)
    - Convention over configuration
    - Consistent project organization
4. Lifecycle management
    - Predefined build phases (clean, compile, test, package, install, deploy)
    - Plugins extend functionality
    - Goals execute specific tasks
5. Multi-module projects
    - Manages parent-child project relationships
    - Builds multiple modules in correct order
    - Shares configuration across modules
6. Plugin ecosystem
    - Large plugin library (compiler, testing, packaging, deployment, etc.)
    - Custom plugins
    - Extensible architecture
7. Repositories
    - Local repository (.m2/repository)
    - Remote repositories (Maven Central, custom)
    - Publishing artifacts
8. Configuration management
    - pom.xml (Project Object Model) centralizes project configuration
    - Profiles for different environments
    - Property management and inheritance
9. Reporting
    - Generates test reports
    - Code coverage
    - Documentation generation
    - Site generation
10. Integration
    - Works with IDEs (IntelliJ, Eclipse, VS Code)
    - CI/CD integration
    - Works with other tools in the Java ecosystem
Maven uses a declarative approach: define what you want in pom.xml, and Maven handles how to do it.

### On Windows, Maven can be used in several ways:

1. **System-installed Maven** (`mvn` command)
   - Requires Maven to be installed separately
   - Added to system PATH
   - Version managed by system administrator/user

2. **Maven Wrapper** (`mvnw` or `mvnw.cmd` on Windows)
   - Self-contained Maven distribution bundled with the project
   - No system installation required
   - Ensures consistent Maven version across all developers
   - Preferred approach for modern projects

## What the Maven Wrapper Does

The Maven Wrapper (`mvnw`/`mvnw.cmd`) is a script that:

1. **Downloads Maven automatically** if not present in `.mvn/wrapper/` directory
2. **Uses a specific Maven version** defined in `.mvn/wrapper/maven-wrapper.properties`
3. **Ensures consistency** - all developers use the same Maven version
4. **Eliminates setup friction** - no need to install Maven manually
5. **Works offline** once downloaded (Maven distribution cached in `.mvn/wrapper/`)

### Wrapper Files:
- `mvnw` / `mvnw.cmd` - Wrapper scripts (Unix/Windows)
- `.mvn/wrapper/maven-wrapper.jar` - Wrapper executable
- `.mvn/wrapper/maven-wrapper.properties` - Configuration (Maven version, download URL)

---

## Quick Reference: Maven Commands on Windows

```powershell
# Using Wrapper
.\mvnw.cmd clean install
.\mvnw.cmd --version
.\mvnw.cmd dependency:tree

# Using System Maven
mvn clean install
mvn --version
mvn dependency:tree

# Common Goals
mvn clean                # Clean build output
mvn compile               # Compile source code
mvn test                 # Run tests
mvn package               # Create JAR/WAR
mvn install               # Install to local repository
mvn deploy                # Deploy to remote repository
```

---

## Configuration Priority (Highest to Lowest)

1. Command-line arguments (`-Dproperty=value`)
2. Project `pom.xml`
3. User `settings.xml` (`%USERPROFILE%\.m2\settings.xml`)
4. Global `settings.xml` (`%MAVEN_HOME%\conf\settings.xml`)
5. Maven defaults
