# Modular Java Application

A demonstration of Java 9+ modularity using the Service Provider Interface (SPI) pattern with Maven multi-module project structure.

## 🏗️ Project Structure

```
modular-app/
├── reporting.api/          # Defines service interfaces
│   ├── src/main/java/
│   │   ├── com/reports/
│   │   │   ├── ReportService.java
│   │   │   └── Logger.java
│   │   └── module-info.java
│   └── pom.xml
├── reporting.generator/    # Implements ReportService
│   ├── src/main/java/
│   │   ├── com/reports/generator/
│   │   │   └── ReportServiceImple.java
│   │   └── module-info.java
│   └── pom.xml
├── reporting.loggers/      # Implements Logger
│   ├── src/main/java/
│   │   ├── com/reports/loggers/
│   │   │   └── DefaultLogger.java
│   │   └── module-info.java
│   └── pom.xml
├── myapp/                  # Main application
│   ├── src/main/java/
│   │   ├── com/app/
│   │   │   └── Main.java
│   │   └── module-info.java
│   └── pom.xml
├── pom.xml                 # Parent POM
├── run.sh                  # Execution script
└── README.md
```

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Build and Run

**Option 1: Using Maven and Java commands**
```bash
# Compile the project
mvn clean compile

# Run the application
java --module-path myapp/target/classes:reporting.api/target/classes:reporting.generator/target/classes:reporting.loggers/target/classes --module myapp/com.app.Main
```

**Option 2: Using the provided script**
```bash
# Make script executable (first time only)
chmod +x run.sh

# Run the application
./run.sh
```

### Expected Output
```
DefaultLogger: Generated Report: This is a detailed report from the generator module
```

## 📚 Key Concepts

### 1. Java Module System (JPMS)
- **Module Declaration**: Each module has a `module-info.java` file
- **Explicit Dependencies**: Modules declare what they require and export
- **Encapsulation**: Internal packages are hidden by default

### 2. Service Provider Interface (SPI)
- **Loose Coupling**: Application depends on interfaces, not implementations
- **Runtime Discovery**: Services are discovered using `ServiceLoader`
- **Pluggable Architecture**: Easy to swap implementations

### 3. Maven Multi-Module Project
- **Centralized Build**: Build all modules with one command
- **Dependency Management**: Shared configuration across modules
- **Incremental Compilation**: Only recompile changed modules

## 🔧 Module Details

### reporting.api
- **Purpose**: Defines service contracts (interfaces)
- **Exports**: `com.reports` package
- **Uses**: `ReportService` and `Logger` interfaces

### reporting.generator
- **Purpose**: Implements report generation service
- **Requires**: `reporting.api`
- **Provides**: `ReportService` implementation

### reporting.loggers
- **Purpose**: Implements logging service
- **Requires**: `reporting.api`
- **Provides**: `Logger` implementation

### myapp
- **Purpose**: Main application that uses services
- **Requires**: All other modules
- **Uses**: ServiceLoader to discover implementations

## 🎯 Design Patterns

### 1. Dependency Injection
```java
// Instead of direct instantiation
// ReportService service = new ReportServiceImple();

// Use ServiceLoader for dependency injection
ReportService service = ServiceLoader.load(ReportService.class)
    .findFirst()
    .orElseThrow(() -> new RuntimeException("Service not found"));
```

### 2. Interface Segregation
- `ReportService`: Focused on report generation
- `Logger`: Focused on logging functionality

### 3. Factory Pattern
- `ServiceLoader` acts as a factory for creating service instances

## 🔄 Extending the Application

### Adding a New Report Service Implementation
1. Create a new module (e.g., `reporting.advanced`)
2. Implement `ReportService` interface
3. Register in `module-info.java`:
   ```java
   provides com.reports.ReportService with com.reports.advanced.AdvancedReportService;
   ```
4. Add module to main application's module path

### Adding a New Logger Implementation
1. Create a new module (e.g., `reporting.filelogger`)
2. Implement `Logger` interface
3. Register in `module-info.java`:
   ```java
   provides com.reports.Logger with com.reports.filelogger.FileLogger;
   ```

## 🧪 Testing

### Creating Mock Implementations
```java
module reporting.test {
    requires reporting.api;
    provides com.reports.ReportService with com.reports.test.MockReportService;
    provides com.reports.Logger with com.reports.test.MockLogger;
}
```

## 🌟 Benefits

- **Modularity**: Clear separation of concerns
- **Extensibility**: Easy to add new implementations
- **Testability**: Simple to create mock implementations
- **Maintainability**: Well-defined module boundaries
- **Performance**: Only load required modules

## 🔗 Related Concepts

This project demonstrates concepts used in:
- **JDBC Drivers**: Database drivers loaded via SPI
- **Logging Frameworks**: SLF4J service provider pattern
- **Plugin Systems**: Extensible application architectures
- **Microservices**: Service discovery patterns

## 📝 License

This project is for educational purposes to demonstrate Java modularity concepts.

---

**Note**: This project requires Java 11+ due to the use of the Java Platform Module System (JPMS).
