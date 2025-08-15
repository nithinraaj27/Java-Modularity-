#!/bin/bash

# Compile the project
echo "Compiling the project..."
mvn clean compile

# Run the application
echo "Running the application..."
java --module-path myapp/target/classes:reporting.api/target/classes:reporting.generator/target/classes:reporting.loggers/target/classes --module myapp/com.app.Main
