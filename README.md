# Hospital Appointment Booking System

A web application for hospital appointment booking with email notifications, built using Java Spring Boot and HTML.

## Features

- **Online Appointment Booking**: Patients can book appointments online through a user-friendly web interface
- **Email Notifications**: Automatic email confirmations and reminders for appointments
- **Doctor Management**: View available doctors and their specializations
- **Appointment Management**: View, update, and cancel appointments
- **Patient Registration**: Patient information management
- **Responsive Design**: Mobile-friendly interface using Bootstrap

## Technology Stack

- **Backend**: Java 17, Spring Boot 3.2.0
- **Database**: H2 In-Memory Database (for development)
- **Frontend**: HTML, Bootstrap 5, Thymeleaf
- **Email**: JavaMail (Gmail SMTP)
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Gmail account (for email notifications)

## Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/Devadharshini3612/Hospital_Appointment_Booking.git
cd Hospital_Appointment_Booking
```

### 2. Quick Start with Docker (Recommended)

```bash
# Build and run with Docker
docker-compose up --build

# Or use the provided script
./docker-run-github.bat  # Windows
./docker-run-github.sh   # Linux/Mac
```

The application will be available at: **http://localhost:8081**

### 2. Configure Email Settings

Edit `src/main/resources/application.properties` and update the email configuration:

```properties
# Email Configuration (Gmail SMTP)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

**Important**: For Gmail, you need to:
1. Enable 2-factor authentication
2. Generate an App Password (not your regular password)
3. Use the App Password in the configuration

### 3. Build and Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

### 4. Access the Application

- **Web Interface**: http://localhost:8081
- **H2 Database Console**: http://localhost:8081/h2-console
  - JDBC URL: `jdbc:h2:mem:appointments`
  - Username: `sa`
  - Password: (leave empty)

## API Endpoints

### Appointments
- `POST /api/appointments` - Create a new appointment
- `GET /api/appointments` - Get all appointments
- `GET /api/appointments/{id}` - Get appointment by ID
- `PUT /api/appointments/{id}/status` - Update appointment status
- `DELETE /api/appointments/{id}` - Cancel appointment

### Patients
- `POST /api/patients` - Create a new patient
- `GET /api/patients` - Get all patients
- `GET /api/patients/{id}` - Get patient by ID
- `PUT /api/patients/{id}` - Update patient information

### Doctors
- `GET /api/doctors` - Get all doctors
- `GET /api/doctors/{id}` - Get doctor by ID
- `GET /api/doctors/specialization/{specialization}` - Get doctors by specialization

## Usage

### Booking an Appointment

1. Navigate to http://localhost:8081
2. Click "Book Appointment"
3. Fill in patient information
4. Select a doctor and appointment time
5. Provide reason for visit
6. Submit the form
7. Receive email confirmation

### Managing Appointments

- View all appointments at http://localhost:8081/appointments
- Cancel appointments (if status is SCHEDULED or CONFIRMED)
- Check appointment status and details

## Database Schema

The application uses the following entities:

- **Patient**: Stores patient information (name, email, phone, etc.)
- **Doctor**: Stores doctor information (name, specialization, availability, etc.)
- **Appointment**: Links patients and doctors with appointment details

## Email Notifications

The system sends the following email notifications:

1. **Appointment Confirmation**: Sent when an appointment is successfully booked
2. **Appointment Reminder**: Can be sent before the appointment (implementation needed)
3. **Appointment Cancellation**: Sent when an appointment is cancelled

## Sample Data

The application automatically initializes with sample doctors in various specializations:
- Cardiology
- Dermatology
- Pediatrics
- Orthopedics
- Neurology
- Gynecology

## Development

### Project Structure

```
src/
├── main/
│   ├── java/com/hospital/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST and web controllers
│   │   ├── model/          # Entity models
│   │   ├── repository/     # Data access layer
│   │   ├── service/        # Business logic
│   │   └── AppointmentBookingApplication.java
│   └── resources/
│       ├── templates/      # HTML templates
│       └── application.properties
```

### Adding New Features

1. Create entity models in `model/` package
2. Create repository interfaces in `repository/` package
3. Implement business logic in `service/` package
4. Create controllers in `controller/` package
5. Add HTML templates in `templates/` directory

## Troubleshooting

### Common Issues

1. **Email not sending**: Check Gmail configuration and App Password
2. **Database connection issues**: Ensure H2 database is properly configured
3. **Port already in use**: Change the port in `application.properties`

### Logs

Check the console output for application logs and error messages.

## Docker Deployment

### Quick Start with Docker

```bash
# Clone the repository
git clone https://github.com/Devadharshini3612/Hospital_Appointment_Booking.git
cd Hospital_Appointment_Booking

# Build and run with Docker Compose
docker-compose up --build

# Or build and run manually
docker build -t hospital-appointment-booking .
docker run -p 8081:8081 hospital-appointment-booking
```

### Docker Features

- ✅ **One-command deployment**
- ✅ **Automatic dependency management**
- ✅ **Consistent environment**
- ✅ **Easy scaling**
- ✅ **Production-ready configuration**

## GitHub Repository

This project is hosted on GitHub. You can:

- **View the source code**: [https://github.com/Devadharshini3612/Hospital_Appointment_Booking](https://github.com/Devadharshini3612/Hospital_Appointment_Booking)
- **Report issues**: Use the Issues tab on GitHub
- **Contribute**: Fork the repository and submit pull requests
- **Star the project**: If you find it useful!

## License

This project is licensed under the MIT License.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## Support

For support and questions, please contact the development team.
