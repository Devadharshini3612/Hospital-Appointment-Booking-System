#!/bin/bash
echo "Starting Hospital Appointment Booking System..."
echo ""
echo "Make sure you have:"
echo "1. Java 17 or higher installed"
echo "2. Maven installed"
echo "3. Configured email settings in application.properties"
echo ""
read -p "Press Enter to continue..."
echo ""
echo "Building and running the application..."
mvn clean spring-boot:run



