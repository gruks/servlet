#!/bin/bash

echo "========================================"
echo "Student Management Portal Deployment"
echo "========================================"

# Set your Tomcat installation path here
TOMCAT_HOME="/opt/tomcat"  # Update this path

# Check if Tomcat directory exists
if [ ! -d "$TOMCAT_HOME" ]; then
    echo "ERROR: Tomcat directory not found at $TOMCAT_HOME"
    echo "Please update TOMCAT_HOME variable in this script"
    exit 1
fi

# Build the project
echo "Building project..."
mvn clean package
if [ $? -ne 0 ]; then
    echo "ERROR: Build failed"
    exit 1
fi

# Check if WAR file exists
if [ ! -f "target/StudentManagementPortal.war" ]; then
    echo "ERROR: WAR file not found"
    exit 1
fi

# Stop Tomcat (optional)
echo "Stopping Tomcat..."
$TOMCAT_HOME/bin/shutdown.sh
sleep 5

# Remove old deployment
if [ -d "$TOMCAT_HOME/webapps/StudentManagementPortal" ]; then
    echo "Removing old deployment..."
    rm -rf "$TOMCAT_HOME/webapps/StudentManagementPortal"
fi
if [ -f "$TOMCAT_HOME/webapps/StudentManagementPortal.war" ]; then
    rm "$TOMCAT_HOME/webapps/StudentManagementPortal.war"
fi

# Copy new WAR file
echo "Deploying WAR file..."
cp target/StudentManagementPortal.war "$TOMCAT_HOME/webapps/"
if [ $? -ne 0 ]; then
    echo "ERROR: Failed to copy WAR file"
    exit 1
fi

# Start Tomcat
echo "Starting Tomcat..."
$TOMCAT_HOME/bin/startup.sh

echo "========================================"
echo "Deployment completed successfully!"
echo "========================================"
echo "Access your application at:"
echo "http://localhost:8080/StudentManagementPortal/login.jsp"
echo ""
echo "Demo credentials:"
echo "Username: admin"
echo "Password: admin123"
echo "========================================"