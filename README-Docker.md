# Hospital Appointment Booking - Docker Deployment

This guide explains how to deploy the Hospital Appointment Booking application using Docker.

## Prerequisites

- Docker Desktop installed and running
- Git (to clone the repository)

## Quick Start

### Option 1: Using Docker Compose (Recommended)

1. **Build and run the application:**
   ```bash
   docker-compose up --build
   ```

2. **Access the application:**
   - Application: http://localhost:8081
   - H2 Database Console: http://localhost:8081/h2-console

3. **Stop the application:**
   ```bash
   docker-compose down
   ```

### Option 2: Using Docker Commands

1. **Build the Docker image:**
   ```bash
   docker build -t hospital-appointment-booking:latest .
   ```

2. **Run the container:**
   ```bash
   docker run -p 8081:8081 hospital-appointment-booking:latest
   ```

3. **Access the application:**
   - Application: http://localhost:8081

## Windows Users

Use the provided batch files for easy deployment:

1. **Build the application:**
   ```cmd
   docker-build.bat
   ```

2. **Run the application:**
   ```cmd
   docker-run.bat
   ```

## Application Features

- **Home Page**: http://localhost:8081
- **Book Appointment**: http://localhost:8081/book
- **View Appointments**: http://localhost:8081/appointments
- **Login/Register**: http://localhost:8081/login, http://localhost:8081/register
- **H2 Database Console**: http://localhost:8081/h2-console

## Test Users

The application comes with pre-configured test users:

- **Patient**: username: `patient1`, password: `password123`
- **Doctor**: username: `doctor1`, password: `password123`
- **Admin**: username: `admin`, password: `admin123`

## Configuration

### Environment Variables

You can customize the application using environment variables:

```bash
# Email configuration
MAIL_USERNAME=your-email@gmail.com
MAIL_PASSWORD=your-app-password

# Java memory settings
JAVA_OPTS=-Xmx1g -Xms512m

# Spring profile
SPRING_PROFILES_ACTIVE=docker
```

### Docker Compose Override

Create a `docker-compose.override.yml` file to customize settings:

```yaml
version: '3.8'
services:
  hospital-app:
    environment:
      - MAIL_USERNAME=your-email@gmail.com
      - MAIL_PASSWORD=your-app-password
      - JAVA_OPTS=-Xmx1g -Xms512m
```

## Production Deployment

### Using External Database

To use PostgreSQL instead of H2:

1. **Uncomment the PostgreSQL service in `docker-compose.yml`**
2. **Update `application-docker.properties`** with PostgreSQL settings
3. **Set environment variables** for database connection

### Health Checks

The application includes health checks that verify:
- Application is running
- Database connectivity
- All endpoints are accessible

### Logging

Application logs are stored in the `./logs` directory and can be accessed via:
```bash
docker-compose logs -f hospital-app
```

## Troubleshooting

### Common Issues

1. **Port already in use:**
   ```bash
   # Change port in docker-compose.yml
   ports:
     - "8082:8081"  # Use port 8082 instead
   ```

2. **Docker build fails:**
   ```bash
   # Clean Docker cache
   docker system prune -a
   docker-compose build --no-cache
   ```

3. **Application won't start:**
   ```bash
   # Check logs
   docker-compose logs hospital-app
   
   # Check if port is available
   netstat -an | findstr :8081
   ```

### Performance Tuning

For production environments, consider:

1. **Increase memory limits:**
   ```yaml
   environment:
     - JAVA_OPTS=-Xmx2g -Xms1g
   ```

2. **Use multi-stage builds** for smaller images
3. **Add resource limits** in docker-compose.yml
4. **Use external database** for data persistence

## Security Notes

- The application runs as a non-root user inside the container
- Default passwords should be changed in production
- Email credentials should be set via environment variables
- Consider using Docker secrets for sensitive data

## Support

For issues or questions:
1. Check the application logs: `docker-compose logs hospital-app`
2. Verify Docker is running: `docker version`
3. Check port availability: `netstat -an | findstr :8081`









