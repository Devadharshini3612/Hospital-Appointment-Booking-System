# 🏥 Hospital Appointment Booking System - Complete Hosting Guide

## 🌟 Overview
This is a comprehensive Spring Boot application for managing hospital appointments with full Docker support and GitHub hosting capabilities.

## 🚀 Live Application Status
**Current Status:** ✅ Running Successfully  
**Local URL:** http://localhost:8081  
**Docker Status:** Active and Healthy  

## 📋 Features
- ✅ **User Management:** Patient, Doctor, and Admin registration/login
- ✅ **Appointment Booking:** Schedule and manage appointments
- ✅ **Email Notifications:** Automated email confirmations
- ✅ **Admin Dashboard:** Complete administration panel
- ✅ **Docker Support:** Fully containerized application
- ✅ **CI/CD Ready:** GitHub Actions workflow included

## 🔧 Default Access Credentials
| Role | Username | Password |
|------|----------|----------|
| Patient | patient1 | password123 |
| Doctor | doctor1 | password123 |
| Admin | admin | admin123 |

## 🐳 Docker Deployment

### Quick Start with Docker
```bash
# Build and run with Docker Compose
docker-compose up -d

# Or run directly with Docker
docker build -t hospital-app .
docker run -p 8081:8081 hospital-app
```

### Docker Commands Available
- `docker-build.bat` - Build Docker image
- `docker-run.bat` - Run Docker container
- `docker-compose.yml` - Full stack deployment

## 📁 Project Structure
```
happ/
├── src/main/java/          # Spring Boot application
├── src/main/resources/     # Configuration and templates
├── Dockerfile             # Docker configuration
├── docker-compose.yml     # Multi-container setup
├── pom.xml               # Maven dependencies
└── .github/workflows/    # CI/CD automation
```

## 🎯 GitHub Hosting Instructions

### Step 1: Create New GitHub Repository
1. Go to https://github.com/new
2. Name it: `Hospital-Appointment-Booking-System`
3. Make it public
4. Don't initialize with README (we have our own)

### Step 2: Connect Local to GitHub
```bash
# Remove old remote (if exists)
git remote remove origin

# Add new repository
git remote add origin https://github.com/YOUR_USERNAME/Hospital-Appointment-Booking-System.git

# Push to GitHub
git push -u origin main
```

### Step 3: Enable GitHub Actions
1. Go to repository Settings → Actions → General
2. Ensure "Allow all actions and reusable workflows" is selected
3. The workflow will automatically run on push to main branch

## 🔄 GitHub Actions Workflow
The included workflow (`.github/workflows/docker-deploy.yml`) automatically:
- ✅ Builds the Java application with Maven
- ✅ Creates and tests Docker image
- ✅ Pushes to Docker Hub (when secrets configured)
- ✅ Uploads artifacts for download

### Required Secrets for Docker Hub
Add these to GitHub Settings → Secrets → Actions:
- `DOCKER_USERNAME`: Your Docker Hub username
- `DOCKER_PASSWORD`: Your Docker Hub password

## 🌐 Accessing Your Application

### Local Development
```bash
# Run Spring Boot directly
./mvnw spring-boot:run

# Or use the batch file
run-hospital-app.bat
```

### Production Docker
```bash
# Pull from Docker Hub (after deployment)
docker pull yourusername/hospital-appointment-booking:latest

# Run with proper port mapping
docker run -d -p 8081:8081 yourusername/hospital-appointment-booking
```

## 🔍 Troubleshooting

### Common Issues:
1. **Port 8081 in use:** Stop other services or change port in application.properties
2. **Database errors:** Check H2 configuration in application.properties
3. **Email not working:** Configure SMTP settings in application.properties
4. **Docker build fails:** Ensure Docker daemon is running

### Health Check
Access these endpoints to verify:
- Application: http://localhost:8081
- Actuator Health: http://localhost:8081/actuator/health (when enabled)

## 📞 Support
The application includes comprehensive logging. Check console output and logs for debugging information.

---
**🎉 Your Hospital Appointment Booking System is ready for hosting!**  
Follow the GitHub hosting instructions above to get your repository online with automated deployments.