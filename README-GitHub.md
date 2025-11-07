# Hospital Appointment Booking System - GitHub Hosting

## 🚀 GitHub Repository
Your application is now hosted on GitHub at: **https://github.com/Devadharshini3612/Hospital_Appointment_Booking**

## 📦 Docker Hub Deployment
The application is configured for automatic deployment to Docker Hub when you push changes to the main branch.

### Required GitHub Secrets
To enable Docker Hub deployment, you need to add these secrets to your GitHub repository:

1. Go to your repository Settings → Secrets and variables → Actions
2. Add these secrets:
   - `DOCKER_USERNAME`: Your Docker Hub username
   - `DOCKER_PASSWORD`: Your Docker Hub password or access token

### Docker Image
Once deployed, your Docker image will be available at:
```
docker pull [YOUR_DOCKER_USERNAME]/hospital-appointment-booking:latest
```

## 🌐 Live Application
Your application runs on port 8081 and includes:
- ✅ User registration and authentication
- ✅ Doctor appointment booking system
- ✅ Email notifications
- ✅ Admin dashboard
- ✅ Patient and doctor management

### Default Users
- **Patient:** patient1 / password123
- **Doctor:** doctor1 / password123  
- **Admin:** admin / admin123

## 🔄 GitHub Actions Workflow
The repository includes an automated CI/CD pipeline that:
1. Builds the Java application with Maven
2. Creates and tests the Docker image
3. Pushes the image to Docker Hub (when secrets are configured)
4. Uploads the Docker image as an artifact

## 🚀 Quick Start
1. **Local Development:** Use `run-hospital-app.bat`
2. **Docker Local:** Use `docker-compose up`
3. **Docker Hub:** Pull and run the image from Docker Hub
4. **GitHub:** Push to main branch to trigger automatic deployment

## 📋 Features
- Spring Boot backend with Thymeleaf templates
- H2 database (configurable for production)
- Spring Security authentication
- Email notifications via SMTP
- Responsive web interface
- Docker containerization
- GitHub Actions CI/CD

## 🔧 Configuration
- Application properties: `src/main/resources/application.properties`
- Docker configuration: `Dockerfile` and `docker-compose.yml`
- GitHub workflow: `.github/workflows/docker-deploy.yml`

Your application is now successfully hosted on GitHub and ready for Docker Hub deployment! 🎉